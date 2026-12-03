
import java.util.List;
import java.util.Scanner;

// Sealed interface restricts which types can implement Shape
sealed interface Shape permits Circle, Rectangle, Triangle {
}

// Records automatically provide constructors, accessors,
// equals(), hashCode(), and toString()
record Circle(double radius) implements Shape {
    Circle {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
    }
}

record Rectangle(double length, double width) implements Shape {
    Rectangle {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException(
                "Length and width must be positive"
            );
        }
    }
}

record Triangle(double a, double b, double c) implements Shape {
    Triangle {
        if (a <= 0 || b <= 0 || c <= 0 ||
            a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Invalid triangle sides");
        }
    }
}

public class ShapeInvoiceLab {

    // Exhaustive pattern-matching switch expression
    static double calculateArea(Shape shape) {

        return switch (shape) {
            case Circle circle ->
                Math.PI * circle.radius() * circle.radius();

            case Rectangle rectangle ->
                rectangle.length() * rectangle.width();

            case Triangle triangle -> {
                double s = (triangle.a() + triangle.b() + triangle.c()) / 2;
                yield Math.sqrt(
                    s * (s - triangle.a()) *
                    (s - triangle.b()) *
                    (s - triangle.c())
                );
            }
        };
    }

    // Invoice email template using a text block
    static String createInvoiceEmail(
            String customerName, int invoiceNumber, double amount) {

        return """
                Subject: Invoice #%d - Payment Details

                Dear %s,

                Thank you for choosing our service.

                Your invoice details are:

                Invoice Number : %d
                Customer Name  : %s
                Total Amount   : Rs. %.2f

                Please complete your payment before the due date.

                Thank you,
                Billing Department
                """.formatted(
                    invoiceNumber,
                    customerName,
                    invoiceNumber,
                    customerName,
                    amount
                );
    }

    // Demonstrate immutable List.of()
    static void demonstrateImmutableList() {

        List<String> products = List.of(
            "Laptop", "Keyboard", "Mouse"
        );

        System.out.println("\nOriginal Products: " + products);

        try {
            products.add("Monitor");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                "Exception caught: List.of() creates an immutable list."
            );
        }
    }

    // Clean input using strip() and isBlank()
    static String cleanInput(String input) {

        String cleaned = input.strip();

        if (cleaned.isBlank()) {
            throw new IllegalArgumentException(
                "Input cannot be empty or blank"
            );
        }

        return cleaned;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Demonstrate records and sealed types
        List<Shape> shapes = List.of(
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(3, 4, 5)
        );

        System.out.println("=== SHAPE AREA CALCULATOR ===");

        for (Shape shape : shapes) {
            System.out.printf(
                "%s -> Area: %.2f%n",
                shape,
                calculateArea(shape)
            );
        }

        // 2. Demonstrate String strip() and isBlank()
        System.out.println("\n=== INPUT CLEANING ===");

        System.out.print("Enter customer name: ");
        String customerName = cleanInput(scanner.nextLine());

        System.out.println("Cleaned name: [" + customerName + "]");

        // 3. Demonstrate text block invoice email
        String invoice = createInvoiceEmail(
            customerName, 1001, 2500.00
        );

        System.out.println("\n=== INVOICE EMAIL ===");
        System.out.println(invoice);

        // 4. Demonstrate immutable List.of()
        demonstrateImmutableList();

        scanner.close();
    }
}
