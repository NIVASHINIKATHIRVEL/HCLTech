
import java.util.List;
import java.util.Optional;

public class StudentSearch {

    public static Optional<Student> findById(
            List<Student> students, int studentId) {

        return students.stream()
                .filter(student -> student.getStudentId() == studentId)
                .findFirst();
    }
}
