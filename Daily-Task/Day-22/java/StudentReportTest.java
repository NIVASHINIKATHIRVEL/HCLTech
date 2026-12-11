
import java.util.*;

public class StudentReportTest {

    public static void main(String[] args) {

        List<Student> students = StudentReport.getStudents();

        // Test 1: Passed students count
        long passed = StudentReport.countPassedStudents(students);

        if (passed != 7) {
            throw new AssertionError(
                    "Expected 7 passed students, got " + passed);
        }

        System.out.println("Test 1 PASSED");

        // Test 2: Department averages
        Map<String, Double> averages =
                StudentReport.departmentAverages(students);

        if (Math.abs(averages.get("IT") - 86.50) > 0.001
                || Math.abs(averages.get("CSE") - 80.00) > 0.001
                || Math.abs(averages.get("ECE") - 73.00) > 0.001) {

            throw new AssertionError(
                    "Department averages are incorrect: " + averages);
        }

        System.out.println("Test 2 PASSED");

        // Test 3: Top three students
        List<Student> topThree =
                StudentReport.topThreeStudents(students);

        List<String> expectedNames =
                List.of("Ravi", "Priya", "Nithya");

        List<String> actualNames = topThree.stream()
                .map(Student::name)
                .toList();

        if (!actualNames.equals(expectedNames)) {
            throw new AssertionError(
                    "Expected " + expectedNames + ", got " + actualNames);
        }

        System.out.println("Test 3 PASSED");

        System.out.println("\nAll Java tests passed!");
    }
}
