import java.util.*;
import java.util.function.*;
public class StudentManagement {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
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

        // Predicate: Check whether student scored 50 or above
        Predicate<Student> passed = student -> student.getMarks() >= 50;

        // Function: Convert student details into a display string
        Function<Student, String> display = student ->
                "Student ID: " + student.getStudentId()
                + ", Name: " + student.getName()
                + ", Marks: " + student.getMarks();

        // Consumer: Print the student details
        Consumer<String> print = System.out::println;

        System.out.println("STUDENTS WHO SCORED 50 OR ABOVE");
        System.out.println("--------------------------------");

        students.stream()
                .filter(passed)
                .map(display)
                .forEach(print);
    }
}
