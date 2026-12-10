
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Student {

    private int studentId;
    private String studentName;
    private String department;
    private int semester;
    private double mark1;
    private double mark2;
    private double mark3;

    public Student(int studentId, String studentName,
                   String department, int semester,
                   double mark1, double mark2, double mark3) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getTotalMarks() {
        return mark1 + mark2 + mark3;
    }

    public double getPercentage() {
        return getTotalMarks() / 3.0;
    }

    public double getAverage() {
        return getPercentage();
    }

    public void display() {
        System.out.printf(
            "%-5d %-15s %-12s %-8d %-10.2f %-10.2f%n",
            studentId, studentName, department,
            semester, getTotalMarks(), getPercentage()
        );
    }
}

public class StudentPerformanceSystem {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", "IT", 6, 85, 90, 88));
        students.add(new Student(102, "Priya", "CSE", 6, 92, 95, 90));
        students.add(new Student(103, "Kumar", "ECE", 6, 65, 70, 68));
        students.add(new Student(104, "Divya", "IT", 6, 80, 85, 82));
        students.add(new Student(105, "Rahul", "CSE", 6, 75, 78, 80));
        students.add(new Student(106, "Sneha", "ECE", 6, 88, 92, 90));
        students.add(new Student(107, "Vijay", "IT", 6, 60, 65, 70));
        students.add(new Student(108, "Anu", "CSE", 6, 95, 98, 97));
        students.add(new Student(109, "Karthik", "ECE", 6, 72, 75, 78));
        students.add(new Student(110, "Meena", "IT", 6, 90, 88, 92));

        System.out.println("===== ALL STUDENT RECORDS =====");

        students.forEach(Student::display);

        System.out.println("\n===== STUDENTS ABOVE 75% =====");

        Predicate<Student> highPerformance =
                s -> s.getPercentage() > 75;

        students.stream()
                .filter(highPerformance)
                .forEach(Student::display);

        double average = students.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

        System.out.printf(
                "\nOverall Average Percentage: %.2f%%\n",
                average
        );

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(
                        Student::getTotalMarks
                ));

        System.out.println("\n===== TOPPER =====");

        topper.ifPresent(Student::display);

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ));

        System.out.println("\n===== DEPARTMENT-WISE STUDENTS =====");

        departmentGroups.forEach((department, list) -> {
            System.out.println("\nDepartment: " + department);

            list.forEach(Student::display);
        });

        System.out.println("\n===== SORTED BY TOTAL MARKS =====");

        students.stream()
                .sorted(Comparator.comparingDouble(
                        Student::getTotalMarks
                ).reversed())
                .forEach(Student::display);

        System.out.println("\n===== SEARCH STUDENT =====");

        int searchId = 105;

        Optional<Student> result = students.stream()
                .filter(s -> s.getStudentId() == searchId)
                .findFirst();

        result.ifPresentOrElse(
                Student::display,
                () -> System.out.println("Student not found!")
        );

     
        List<String> subjects = List.of(
                "Java", "Database", "Operating Systems"
        );

        System.out.println("\nSubjects: " + subjects);

       
        System.out.println("\n===== GENERATING REPORT =====");

        CompletableFuture<Void> report =
                CompletableFuture.runAsync(() -> {

            System.out.println("\n===== PERFORMANCE REPORT =====");

            departmentGroups.forEach((department, list) -> {

                double deptAverage = list.stream()
                        .mapToDouble(Student::getPercentage)
                        .average()
                        .orElse(0.0);

                long count = list.size();

                System.out.println("\nDepartment: " + department);
                System.out.println("Total Students: " + count);

                System.out.printf(
                        "Average Percentage: %.2f%%\n",
                        deptAverage
                );

                long passed = list.stream()
                        .filter(s -> s.getPercentage() >= 40)
                        .count();

                System.out.println("Passed Students: " + passed);
            });

        });

        report.join();

        System.out.println("\nReport Generation Completed!");
    }
}
