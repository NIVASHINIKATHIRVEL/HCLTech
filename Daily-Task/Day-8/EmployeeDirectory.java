import java.util.*;
public class EmployeeDirectory {

    static class Employee implements Comparable<Employee> {

        private int id;
        private String name;
        private String department;
        private double salary;

        public Employee(int id, String name,
                        String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public double getSalary() {
            return salary;
        }
        @Override
        public int compareTo(Employee other) {
            return Integer.compare(this.id, other.id);
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;

            if (!(obj instanceof Employee)) return false;

            Employee other = (Employee) obj;
            return this.id == other.id;
        }
        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }

        @Override
        public String toString() {
            return id + " | " + name + " | "
                    + department + " | " + salary;
        }
    }
    static class BrokenEmployee {

        int id;

        BrokenEmployee(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;

            if (!(obj instanceof BrokenEmployee)) return false;

            BrokenEmployee other = (BrokenEmployee) obj;
            return this.id == other.id;
        }

        // Intentionally missing hashCode()
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(105, "Arun", "IT", 65000),
            new Employee(102, "Priya", "HR", 55000),
            new Employee(103, "Kavin", "IT", 75000),
            new Employee(101, "Divya", "Finance", 80000),
            new Employee(104, "Meena", "HR", 60000),
            new Employee(106, "Ravi", "Finance", 90000),
            new Employee(107, "Anu", "IT", 70000)
        );
        System.out.println("1. EMPLOYEE LOOKUP");

        Map<Integer, Employee> employeeMap = new HashMap<>();

        for (Employee e : employees) {
            employeeMap.put(e.getId(), e);
        }

        System.out.println("Employee with ID 103: "
                + employeeMap.get(103));

        System.out.println("\n2. DEPARTMENT FREQUENCY");

        Map<String, Integer> frequency = new HashMap<>();

        for (Employee e : employees) {
            frequency.merge(e.getDepartment(), 1, Integer::sum);
        }

        System.out.println(frequency);

        System.out.println("\n3. DEPARTMENT REPORT");

        Map<String, List<Employee>> departmentReport = new TreeMap<>();

        for (Employee e : employees) {
            departmentReport
                .computeIfAbsent(e.getDepartment(),
                                 k -> new ArrayList<>())
                .add(e);
        }

        for (Map.Entry<String, List<Employee>> entry
                : departmentReport.entrySet()) {

            System.out.println(entry.getKey()
                    + " : " + entry.getValue().size()
                    + " employees");

            for (Employee e : entry.getValue()) {
                System.out.println("   " + e);
            }
        }
        System.out.println("\n4. SORT BY EMPLOYEE ID");

        List<Employee> sortedEmployees = new ArrayList<>(employees);

        Collections.sort(sortedEmployees);

        sortedEmployees.forEach(System.out::println);
        System.out.println("\n5. TOP 5 HIGHEST SALARIES");

        employees.stream()
            .sorted(
                Comparator.comparingDouble(Employee::getSalary)
                    .reversed()
                    .thenComparing(Employee::getName)
                    .thenComparingInt(Employee::getId)
            )
            .limit(5)
            .forEach(System.out::println);

        System.out.println("\n6. MISSING HASHCODE BUG");

        BrokenEmployee b1 = new BrokenEmployee(101);
        BrokenEmployee b2 = new BrokenEmployee(101);

        Map<BrokenEmployee, String> brokenMap = new HashMap<>();
        brokenMap.put(b1, "Employee One");

        System.out.println("Equals result: " + b1.equals(b2));
        System.out.println("HashMap lookup: " + brokenMap.get(b2));

        System.out.println("\n7. EQUALS AND HASHCODE FIX");

        Employee e1 = new Employee(101, "Divya", "Finance", 80000);
        Employee e2 = new Employee(101, "Divya", "Finance", 80000);

        Map<Employee, String> fixedMap = new HashMap<>();
        fixedMap.put(e1, "Employee One");

        System.out.println("Equals result: " + e1.equals(e2));
        System.out.println("HashCodes match: "
                + (e1.hashCode() == e2.hashCode()));
        System.out.println("HashMap lookup: " + fixedMap.get(e2));
    }
}
