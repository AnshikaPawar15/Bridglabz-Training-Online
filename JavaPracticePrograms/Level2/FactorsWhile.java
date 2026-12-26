import java.util.Scanner;
public class FactorsWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();
        if (n > 0) {
            int c = 1;
            while (c < n) { if (n % c == 0) System.out.println(c); c++; }
        } else System.out.println("Please enter a positive integer");
        sc.close();
    }
}
