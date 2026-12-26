import java.util.Scanner;
public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt(), count = 0;
        if (n == 0) count = 1;
        else while (n != 0) { n /= 10; count++; }
        System.out.println("Number of digits: " + count);
        sc.close();
    }
}
