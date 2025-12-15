import java.util.Scanner;

public class PrimeChecker {

    // Checks whether a number is prime and returns the result as text
    static String isPrime(int number) {
        if (number <= 1) return "Isn't prime";
        if (number == 2) return "Is prime";
        if (number % 2 == 0) return "Isn't prime";

        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return "Isn't prime";
            }
        }
        return "Is prime";
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int number = read.nextInt();
        System.out.println(isPrime(number));
        read.close();
    }
}
