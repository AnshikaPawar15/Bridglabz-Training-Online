
import java.util.Scanner;

public class Recursion {

    public int sumofarray(int i, int n, int sum, int[] arr) {

        if (i > n - 1) {
            return sum;
        }

        sum = sum + arr[i];

        return sumofarray(i + 1, n, sum, arr);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        System.out.println("Enter 10 array elements:");

        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        Recursion obj = new Recursion();

        int result = obj.sumofarray(0, arr.length, 0, arr);

        System.out.println("Sum of array elements: " + result);

        sc.close();
    }
}
