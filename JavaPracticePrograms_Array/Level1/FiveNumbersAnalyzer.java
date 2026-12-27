import java.util.Scanner;
public class FiveNumbersAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            int n = arr[i];
            if (n > 0) {
                System.out.println(n + " is positive and " + (n % 2 == 0 ? "even" : "odd"));
            } else if (n < 0) {
                System.out.println(n + " is negative");
            } else {
                System.out.println(n + " is zero");
            }
        }
        int first = arr[0], last = arr[arr.length - 1];
        if (first == last) System.out.println("First and last elements are equal");
        else if (first > last) System.out.println("First element is greater than last");
        else System.out.println("First element is less than last");
        sc.close();
    }
}
