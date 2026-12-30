package com.example.day38.clinic;

import java.math.BigDecimal;

public final class SolidExamples {
    private SolidExamples() {
    }

    public static final class SingleResponsibility {
        public static final class BadInvoice {
            private final BigDecimal amount;

            public BadInvoice(BigDecimal amount) {
                this.amount = amount;
            }

            public BigDecimal totalWithTax(BigDecimal taxRate) {
                return amount.multiply(BigDecimal.ONE.add(taxRate));
            }

            public String print() {
                return "Invoice total: " + amount;
            }
        }

        public record Invoice(BigDecimal amount) {
        }

        public static final class InvoiceCalculator {
            public BigDecimal totalWithTax(Invoice invoice, BigDecimal taxRate) {
                return invoice.amount().multiply(BigDecimal.ONE.add(taxRate));
            }
        }

        public static final class InvoicePrinter {
            public String format(Invoice invoice) {
                return "Invoice total: " + invoice.amount();
            }
        }
    }

    public static final class OpenClosed {
        public static final class BadDiscountCalculator {
            public BigDecimal calculate(String customerType, BigDecimal amount) {
                return switch (customerType) {
                    case "member" -> amount.multiply(new BigDecimal("0.90"));
                    case "student" -> amount.multiply(new BigDecimal("0.95"));
                    default -> amount;
                };
            }
        }

        public interface DiscountPolicy {
            BigDecimal apply(BigDecimal amount);
        }

        public static final class MemberDiscount implements DiscountPolicy {
            @Override
            public BigDecimal apply(BigDecimal amount) {
                return amount.multiply(new BigDecimal("0.90"));
            }
        }

        public static final class StudentDiscount implements DiscountPolicy {
            @Override
            public BigDecimal apply(BigDecimal amount) {
                return amount.multiply(new BigDecimal("0.95"));
            }
        }
    }

    public static final class LiskovSubstitution {
        public static class BadRectangle {
            private int width;
            private int height;

            public void setWidth(int width) {
                this.width = width;
            }

            public void setHeight(int height) {
                this.height = height;
            }

            public int area() {
                return width * height;
            }
        }

        public static final class BadSquare extends BadRectangle {
            @Override
            public void setWidth(int width) {
                super.setWidth(width);
                super.setHeight(width);
            }

            @Override
            public void setHeight(int height) {
                super.setWidth(height);
                super.setHeight(height);
            }
        }

        public interface Shape {
            int area();
        }

        public record Rectangle(int width, int height) implements Shape {
            @Override
            public int area() {
                return width * height;
            }
        }

        public record Square(int side) implements Shape {
            @Override
            public int area() {
                return side * side;
            }
        }
    }

    public static final class InterfaceSegregation {
        public interface BadMachine {
            void print(String document);

            void scan(String document);
        }

        public static final class BasicPrinter implements BadMachine {
            @Override
            public void print(String document) {
            }

            @Override
            public void scan(String document) {
                throw new UnsupportedOperationException("This printer cannot scan");
            }
        }

        public interface Printer {
            void print(String document);
        }

        public interface Scanner {
            void scan(String document);
        }

        public static final class SimplePrinter implements Printer {
            @Override
            public void print(String document) {
            }
        }
    }

    public static final class DependencyInversion {
        public static final class BadReportService {
            private final MySqlDatabase database = new MySqlDatabase();

            public String createReport() {
                return database.loadData();
            }
        }

        public static final class MySqlDatabase {
            public String loadData() {
                return "Report data";
            }
        }

        public interface DataSource {
            String loadData();
        }

        public static final class ReportService {
            private final DataSource dataSource;

            public ReportService(DataSource dataSource) {
                this.dataSource = dataSource;
            }

            public String createReport() {
                return dataSource.loadData();
            }
        }

        public static final class InMemoryDataSource implements DataSource {
            @Override
            public String loadData() {
                return "Report data";
            }
        }
    }
}
