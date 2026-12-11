
import java.util.*;
import java.util.stream.Collectors;

public class StudentReport {

    public static List<Student> getStudents() {
        return List.of(
            new Student(1, "Arun", "IT", 85, 21),
            new Student(2, "Priya", "CSE", 92, 20),
            new Student(3, "Kavin", "IT", 76, 22),
            new Student(4, "Divya", "ECE", 88, 21),
            new Student(5, "Anitha", "CSE", 67, 20),
            new Student(6, "Ravi", "IT", 95, 23),
            new Student(7, "Meena", "ECE", 73, 22),
            new Student(8, "Ajay", "CSE", 81, 21),
            new Student(9, "Nithya", "IT", 90, 20),
            new Student(10, "Suresh", "ECE", 58, 24)
        );
    }

    // Pipeline 1: Count passed students
    public static long countPassedStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.marks() >= 75)
                .count();
    }

    // Pipeline 2: Calculate department-wise average
    public static Map<String, Double> departmentAverages(
            List<Student> students) {

        return students.stream()
                .collect(Collectors.groupingBy(
                    Student::department,
                    Collectors.averagingInt(Student::marks)
                ));
    }

    // Pipeline 3: Find top three students
    public static List<Student> topThreeStudents(
            List<Student> students) {

        return students.stream()
                .sorted(
                    Comparator.comparingInt(Student::marks)
                            .reversed()
                            .thenComparing(Student::name)
                )
                .limit(3)
                .toList();
    }

    public static void main(String[] args) {

        List<Student> students = getStudents();

        System.out.println("Passed students: "
                + countPassedStudents(students));

        System.out.println("\nDepartment-wise averages:");

        departmentAverages(students).forEach(
                (department, average) ->
                    System.out.printf("%s: %.2f%n",
                            department, average)
        );

        System.out.println("\nTop 3 students:");

        topThreeStudents(students).forEach(
                s -> System.out.println(
                        s.name() + " - " + s.marks())
        );
    }
}
