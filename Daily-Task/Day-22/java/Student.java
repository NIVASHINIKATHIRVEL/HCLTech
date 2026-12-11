import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class Student {
    private final int id;
    private final String name;
    private final String department;
    private final int marks;
    private final int age;

    public Student(int id, String name, String department, int marks, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
        this.age = age;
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

    public int getMarks() {
        return marks;
    }

    public int getAge() {
        return age;
    }

    public static long countPassedStudents(List<Student> students) {
        return students.stream()
                .filter(student -> student.getMarks() >= 75)
                .count();
    }

    public static Map<String, Double> averageMarksByDepartment(List<Student> students) {
        return students.stream()
                .collect(Collectors.groupingBy(
                        Student::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.averagingInt(Student::getMarks),
                                average -> Math.round(average * 100.0) / 100.0)));
    }
}


// public record Student(
//         int id,
//         String name,
//         String department,
//         int marks,
//         int age
// ) {
// }
