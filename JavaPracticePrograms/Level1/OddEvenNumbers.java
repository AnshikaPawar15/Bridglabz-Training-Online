import java.util.Scanner;
public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();
        if (n > 0) for (int i = 1; i <= n; i++) System.out.println(i + " is " + (i % 2 == 0 ? "even" : "odd"));
        else System.out.println("Please enter a natural number");
        sc.close();
    }
}
