
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testTotal() {
        assertEquals(240, Main.calculateTotal(80, 90, 70));
    }

    @Test
    void testAverage() {
        assertEquals(80.0, Main.calculateAverage(240));
    }

    @Test
    void testGrade() {
        assertEquals("A", Main.calculateGrade(80));
    }

    @Test
    void testFailGrade() {
        assertEquals("Fail", Main.calculateGrade(30));
    }
}
