import java.util.*;

public class MagicSquare {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter 9 elements:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Calculate first row sum
        int target = 0;

        for (int j = 0; j < 3; j++) {
            target = target + arr[0][j];
        }

        boolean magic = true;

        // Check all rows
        for (int i = 1; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum = sum + arr[i][j];
            }

            if (sum != target) {
                magic = false;
                break;
            }
        }

        // Check all columns
        if (magic) {
            for (int j = 0; j < 3; j++) {
                int sum = 0;

                for (int i = 0; i < 3; i++) {
                    sum = sum + arr[i][j];
                }

                if (sum != target) {
                    magic = false;
                    break;
                }
            }
        }

        // Check diagonals
        if (magic) {
            int diagonal1 = 0;
            int diagonal2 = 0;

            for (int i = 0; i < 3; i++) {
                diagonal1 = diagonal1 + arr[i][i];
                diagonal2 = diagonal2 + arr[i][2 - i];
            }

            if (diagonal1 != target || diagonal2 != target) {
                magic = false;
            }
        }

        if (magic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }

        sc.close();
    }
}