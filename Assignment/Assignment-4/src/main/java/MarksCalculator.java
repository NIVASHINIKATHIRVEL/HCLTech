
public class MarksCalculator {

    public String checkResult(int marks) {

        // Logical defect: should be >= 35
        if (marks >= 35) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public int calculateAverage(int total, int students) {
        return total / students;
    }

    public static void main(String[] args) {

        MarksCalculator calculator = new MarksCalculator();

        System.out.println("Marks: 35");
        System.out.println("Result: "
                + calculator.checkResult(35));

        System.out.println("Average: "
                + calculator.calculateAverage(400, 10));
    }
}
