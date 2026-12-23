import java.util.Scanner;

public class DiagonalSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[][] = new int[3][3];

        System.out.println("Enter 9 elements of 3x3 matrix:");

        // Taking input from user
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int primary = 0;
        int secondary = 0;

        // Calculating diagonal sums
        for (int i = 0; i < 3; i++) {
            primary = primary + arr[i][i];

            secondary = secondary + arr[i][2 - i];
        }

        System.out.println("Primary Diagonal: " + primary);
        System.out.println("Secondary Diagonal: " + secondary);

        sc.close();
    }
}