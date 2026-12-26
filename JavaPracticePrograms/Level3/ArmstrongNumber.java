import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), orig = n, sum = 0;
        while (orig != 0) { int d = orig % 10; sum += d * d * d; orig /= 10; }
        System.out.println(n + (sum == n ? " is an Armstrong Number" : " is not an Armstrong Number"));
        sc.close();
    }
}
