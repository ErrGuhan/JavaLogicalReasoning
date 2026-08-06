import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scan.nextInt();
        boolean isPrime = true;

        // 1. Handle edge cases: numbers <= 1 are not prime
        if (number <= 1) {
            isPrime = false;
        } else { //Optimized loop: check up to square root (i * i <= number)
            for (int i = 2; i*i<= number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break; // Found a factor, exit early!
                }
            }
        }
        
        if (isPrime) {
            System.out.println("The number is Prime.");
        } else {
            System.out.println("The number is not Prime.");
        }

        scan.close();
    }
}
