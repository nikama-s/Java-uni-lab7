public class Utils {
    @FunctionalInterface
    public interface IntPredicate {
        boolean test(int value);
    }

    public static int reverseNumber(int n) {
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }
        return reversed;
    }
}

