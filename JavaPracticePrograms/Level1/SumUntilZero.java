import java.util.Scanner;
public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double v = sc.nextDouble();
        while (v != 0) {
            total += v;
            System.out.print("Enter a number (0 to stop): ");
            v = sc.nextDouble();
        }
        System.out.println("Total sum is: " + total);
        sc.close();
    }
}
