class BuzzTest {
    @Test
    void multipleOf5IsBuzz() {
        assertTrue(Buzz.isBuzz(5));
        assertTrue(Buzz.isBuzz(10));
    }

    @Test
    void notMultipleOf5IsNotBuzz() {
        assertFalse(Buzz.isBuzz(3));
        assertFalse(Buzz.isBuzz(7));
    }
}
