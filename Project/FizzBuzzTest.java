import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    // ----- isFizzBuzz -----
    @Test
    void multipleOf15IsFizzBuzz() {
        assertTrue(FizzBuzz.isFizzBuzz(15));
        assertTrue(FizzBuzz.isFizzBuzz(30));
    }

    @Test
    void onlyMultipleOf3IsNotFizzBuzz() {
        assertFalse(FizzBuzz.isFizzBuzz(3));
    }

    @Test
    void onlyMultipleOf5IsNotFizzBuzz() {
        assertFalse(FizzBuzz.isFizzBuzz(5));
    }

    // ----- convert -----
    @Test
    void convertNormalNumber() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("98", FizzBuzz.convert(98));
    }

    @Test
    void convertFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }

    @Test
    void convertBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(100));
    }

    @Test
    void convertFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }
}