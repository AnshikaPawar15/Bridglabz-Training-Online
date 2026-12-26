import java.util.Scanner;
public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int g = 1, c = n - 1;
        while (c >= 1) { if (n % c == 0) { g = c; break; } c--; }
        System.out.println("Greatest factor beside itself: " + g);
        sc.close();
    }
}
