import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BuzzTest {

    @Test
    void multipleOf5IsBuzz() {
        assertTrue(Buzz.isBuzz(5));
        assertTrue(Buzz.isBuzz(10));
        assertTrue(Buzz.isBuzz(100));
    }

    @Test
    void notMultipleOf5IsNotBuzz() {
        assertFalse(Buzz.isBuzz(1));
        assertFalse(Buzz.isBuzz(3));
        assertFalse(Buzz.isBuzz(7));
    }
}