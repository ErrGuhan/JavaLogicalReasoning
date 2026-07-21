import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scan.nextInt();

        int originalNum = number;
        int reversedNum = 0;

        while (number != 0) {
            int remainder = number % 10;
            reversedNum = reversedNum * 10 + remainder;
            number = number / 10;
        }

        if (originalNum == reversedNum) {
            System.out.println("The number is a palindrome!");
        } else {
            System.out.println("The number is not a palindrome.");
        }

        scan.close();
    }
}
