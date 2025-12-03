import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a natural number (<= 1000): ");
            int n = scanner.nextInt();

            if (n <= 0 || n > 1000) {
                System.out.println("Error: number must be natural and not greater than 1000.");
                return;
            }

            long count = SuperPrimeChecker.countSuperPrimesUpTo(n);

            System.out.println("\nNumber of super prime numbers in range [1, " + n + "]: " + count);
        }
    }
}
