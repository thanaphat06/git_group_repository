public class FizzBuzz {

    // Refactor: เปลี่ยนมาใช้โค้ดของ Fizz และ Buzz
    public static boolean isFizzBuzz(int n) {
        return Fizz.isFizz(n) && Buzz.isBuzz(n);
    }

    public static String convert(int n) {
        if (isFizzBuzz(n)) {
            return "FizzBuzz";      // ต้องเช็คกรณีนี้ก่อน
        }
        if (Fizz.isFizz(n)) {
            return "Fizz";
        }
        if (Buzz.isBuzz(n)) {
            return "Buzz";
        }
        return String.valueOf(n);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}