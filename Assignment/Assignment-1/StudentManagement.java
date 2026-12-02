import java.util.ArrayList;
import java.util.List;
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
        System.out.println("STUDENT DETAILS");
        System.out.println("----------------------------");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("\nTotal Students: " + students.size());
    }
}