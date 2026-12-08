import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class BuzzTest {

    @Test
    public void testBuzzForFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    public void testBuzzForTen() {
        assertEquals("Buzz", FizzBuzz.convert(10));
    }

    @Test
    public void testBuzzForTwenty() {
        assertEquals("Buzz", FizzBuzz.convert(20));
    }
}