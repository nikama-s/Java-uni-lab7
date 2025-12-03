import java.util.stream.IntStream;

public class SuperPrimeChecker {

    public static final Utils.IntPredicate isPrime = (n) -> {
        if (n < 2) return false;
        return IntStream.rangeClosed(2, (int) Math.sqrt(n))
                .allMatch(d -> n % d != 0);
    };

    public static boolean isSuperPrime(int n) {
        if (!isPrime.test(n)) return false;

        int reversed = Utils.reverseNumber(n);

        return isPrime.test(reversed);
    }

    public static long countSuperPrimesUpTo(int n) {
        return IntStream.rangeClosed(1, n)
                .filter(SuperPrimeChecker::isSuperPrime)
                .count();
    }
}

