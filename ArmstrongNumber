import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter which position (n):");
        int number = scan.nextInt();
        int temp = number;
        int temp2 = number;
        int sum = 0;
        int digit = 0;
        while(number!=0){
            number= number/10;
            digit++;
        }
        while(temp!=0){
            int remainder = temp%10;
            sum += Math.pow(remainder,digit);
            temp = temp/10;
        }
        if (temp2 == sum){
            System.out.println("The is an Armstrong Number:");
        }else{
            System.out.println(" The number is not an Armstrong number:");
        }


        scan.close();
    }
}
