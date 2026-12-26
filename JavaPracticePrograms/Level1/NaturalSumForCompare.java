import java.util.Scanner;
public class NaturalSumForCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();
        if (n > 0) {
            int formula = n * (n + 1) / 2, loop = 0;
            for (int i = 1; i <= n; i++) loop += i;
            System.out.println("Formula sum: " + formula);
            System.out.println("For loop sum: " + loop);
            System.out.println("Both computations are correct: " + (formula == loop));
        } else System.out.println("The number " + n + " is not a natural number");
        sc.close();
    }
}
