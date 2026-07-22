import java.util.Scanner;

public class FibonaciFinder {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter which position (n):");
        int n = scan.nextInt();
        int firstNum = 0;
        int secondNum = 1;
        int nextNum = 0;
        for(int i=0; i<n-2; i++){
            nextNum = firstNum + secondNum ;
            firstNum= secondNum;
            secondNum = nextNum;
        }
        System.out.println("The "+ n+ "th Fibonacci number is:"+ nextNum );
        scan.close();
    }
}
