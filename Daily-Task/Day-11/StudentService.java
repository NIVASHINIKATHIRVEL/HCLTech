import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class StudentService {
    
    private final Map<Integer, SpecificStudent> students =
            new HashMap<>();
    private void validateStudent(SpecificStudent student) {

    if (student == null) {
        throw new IllegalArgumentException("Student cannot be null");
    }

    if (student.getId() <= 0) {
        throw new IllegalArgumentException("Invalid student ID");
    }

    if (student.getName() == null || student.getName().trim().isEmpty()) {
        throw new IllegalArgumentException("Invalid student name");
    }

    if (student.getAge() < 1 || student.getAge() > 120) {
        throw new IllegalArgumentException("Invalid student age");
    }

    if (student.getEmail() == null
            || student.getEmail().trim().isEmpty()
            || !student.getEmail().contains("@")) {
        throw new IllegalArgumentException("Invalid student email");
    }
}
    // Add a student
    public void addStudent(SpecificStudent student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (students.containsKey(student.getId())) {
            throw new IllegalArgumentException("Student ID already exists");
        }

        students.put(student.getId(), student);
    }

    // Find a student by ID
    public Optional<SpecificStudent> findStudent(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid student ID");
        }

        return Optional.ofNullable(students.get(id));
    }

    // Update a student's details
    public void updateStudent(SpecificStudent student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (!students.containsKey(student.getId())) {
            throw new IllegalArgumentException("Student not found");
        }

        students.put(student.getId(), student);
    }

    // Delete a student
    public void deleteStudent(int id) {

        if (!students.containsKey(id)) {
            throw new IllegalArgumentException("Student not found");
        }

        students.remove(id);
    }

    // Return all students
    public List<SpecificStudent> getAllStudents() {
        return Collections.unmodifiableList(
                new ArrayList<>(students.values())
        );
    }

    public static void main(String[] args) {

        StudentService service = new StudentService();

        SpecificStudent s1 = new SpecificStudent(
                101, "Arun", 21, "arun@gmail.com");

        SpecificStudent s2 = new SpecificStudent(
                102, "Priya", 20, "priya@gmail.com");

        service.addStudent(s1);
        service.addStudent(s2);

        System.out.println("All Students:");

        for (SpecificStudent student : service.getAllStudents()) {
            System.out.println(student);
        }

        System.out.println("\nSearch Student:");

        Optional<SpecificStudent> result = service.findStudent(101);

        if (result.isPresent()) {
            System.out.println(result.get());
        } else {
            System.out.println("Student not found");
        }

        service.deleteStudent(102);

        System.out.println("\nAfter Deletion:");
        System.out.println(service.getAllStudents());
    }
}