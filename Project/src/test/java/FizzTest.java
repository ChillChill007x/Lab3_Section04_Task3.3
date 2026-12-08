
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzTest {

    @Test
    public void testFizzForThree() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    public void testFizzForSix() {
        assertEquals("Fizz", FizzBuzz.convert(6));
    }

    @Test
    public void testFizzForNine() {
        assertEquals("Fizz", FizzBuzz.convert(9));
    }
}
