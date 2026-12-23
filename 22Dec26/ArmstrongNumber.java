
import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int sum = 0;

        // Count total digits
        int count = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = num;

        // Calculate Armstrong sum
        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + (int) Math.pow(digit, count);

            temp = temp / 10;
        }

        // Check Armstrong number
        if (sum == original) {
            System.out.println(original + " -> Armstrong Number");
        } else {
            System.out.println(original + " -> Not an Armstrong Number");
        }

        sc.close();
    }
}
