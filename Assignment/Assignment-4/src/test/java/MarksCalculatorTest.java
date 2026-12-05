
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MarksCalculatorTest {

    @Test
    void testPassResult() {

        MarksCalculator calculator =
                new MarksCalculator();

        assertEquals("Pass",
                calculator.checkResult(35));
    }

    @Test
    void testFailResult() {

        MarksCalculator calculator =
                new MarksCalculator();

        assertEquals("Fail",
                calculator.checkResult(20));
    }
}
