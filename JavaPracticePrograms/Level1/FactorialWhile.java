import java.util.Scanner;
public class FactorialWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();
        if (n >= 0) {
            long f = 1; int i = 1;
            while (i <= n) { f *= i; i++; }
            System.out.println("Factorial of " + n + " is " + f);
        } else System.out.println("Please enter a positive integer");
        sc.close();
    }
}
