import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean isPrime = n > 1;
        if (isPrime) {
            for (int i = 2; i <= n; i++) {
                if (n % i == 0) { if (i != n) isPrime = false; break; }
            }
        }
        System.out.println(n + (isPrime ? " is a Prime Number" : " is not a Prime Number"));
        sc.close();
    }
}
