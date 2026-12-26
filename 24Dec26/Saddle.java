
import java.util.Scanner;

public class Saddle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter 9 elements:");

        // Input
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Find saddle point
        for (int i = 0; i < 3; i++) {

            int min = arr[i][0];
            int col = 0;

            // Find minimum in row
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

            // Check maximum in column
            int count = 0;

            for (int k = 0; k < 3; k++) {
                if (min >= arr[k][col]) {
                    count++;
                }
            }

            if (count == 3) {
                System.out.println("Saddle Point: " + min);
                System.out.println("Row: " + (i + 1));
                System.out.println("Col: " + (col + 1));
                sc.close();
                return;
            }
        }

        System.out.println("No Saddle Point Found");

        sc.close();
    }
}
