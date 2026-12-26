import java.util.Scanner;
public class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1-99): ");
        int n = sc.nextInt();
        if (n > 0 && n < 100) {
            int c = 100;
            while (c >= 1) { if (c % n == 0) System.out.println(c); c--; }
        } else System.out.println("Please enter a positive integer less than 100");
        sc.close();
    }
}
