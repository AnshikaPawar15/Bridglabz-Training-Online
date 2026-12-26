import java.util.Scanner;
public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), orig = n, sum = 0;
        while (orig != 0) { sum += orig % 10; orig /= 10; }
        System.out.println(n + ((sum != 0 && n % sum == 0) ? " is a Harshad Number" : " is not a Harshad Number"));
        sc.close();
    }
}
