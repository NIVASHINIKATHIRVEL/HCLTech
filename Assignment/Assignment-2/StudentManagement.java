import java.util.*;
import java.util.stream.Collectors;
public class StudentManagement {
    // Switch expression to convert marks into grades
    public static String calculateGrade(double marks) {

        return switch ((int) marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 5 -> "E";
            default -> "F";
        };
    }
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        // Existing student records
        students.add(new Student(101, "Arun", 85.5));
        students.add(new Student(102, "Priya", 92.0));
        students.add(new Student(103, "Kumar", 76.5));
        students.add(new Student(104, "Divya", 88.0));
        students.add(new Student(105, "Rahul", 67.5));
        students.add(new Student(106, "Meena", 95.0));
        students.add(new Student(107, "Karthik", 72.0));
        students.add(new Student(108, "Sneha", 81.5));
        students.add(new Student(109, "Vijay", 90.0));
        students.add(new Student(110, "Anu", 78.5));
        long passedCount = students.stream()
                .filter(student -> student.getMarks() >= 50)
                .count();
        double highestMark = students.stream()
                .mapToDouble(Student::getMarks)
                .max()
                .orElse(0.0);
        double averageMark = students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0.0);

        System.out.println("=== STUDENT STATISTICS ===");
        System.out.println("Total Students: " + students.size());
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Highest Mark: " + highestMark);
        System.out.printf("Average Mark: %.2f%n", averageMark);
        int searchId = 105;

        Optional<Student> result = students.stream()
                .filter(student -> student.getStudentId() == searchId)
                .findFirst();

        System.out.println("\n=== STUDENT SEARCH ===");

        result.ifPresentOrElse(
                student -> System.out.println("Student Found: " + student),
                () -> System.out.println(
                        "Student with ID " + searchId + " not found."
                )
        );
        String studentDetails = students.stream()
                .map(student -> String.format(
                        "ID: %d | Name: %s | Marks: %.2f | Grade: %s",
                        student.getStudentId(),
                        student.getName(),
                        student.getMarks(),
                        calculateGrade(student.getMarks())
                ))
                .collect(Collectors.joining("\n"));

        String report = """
                ==================================
                       STUDENT REPORT
                ==================================
                Total Students : %d
                Passed Students: %d
                Highest Mark   : %.2f
                Average Mark   : %.2f

                STUDENT DETAILS
                ----------------------------------
                %s
                ==================================
                """.formatted(
                        students.size(),
                        passedCount,
                        highestMark,
                        averageMark,
                        studentDetails
                );

        System.out.println("\n" + report);
    }
}
