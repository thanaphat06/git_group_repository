import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FizzTest {
    @Test
    void multipleOf3IsFizz() {
        assertTrue(Fizz.isFizz(3));
        assertTrue(Fizz.isFizz(9));
    }

    @Test
    void notMultipleOf3IsNotFizz() {
        assertFalse(Fizz.isFizz(4));
        assertFalse(Fizz.isFizz(5));
    }
}