import java.util.Scanner;
public class FactorialFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();
        if (n >= 0) {
            long f = 1;
            for (int i = 1; i <= n; i++) f *= i;
            System.out.println("Factorial of " + n + " is " + f);
        } else System.out.println("Please enter a positive integer");
        sc.close();
    }
}
