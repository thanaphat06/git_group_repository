class FizzBuzzTest {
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
}