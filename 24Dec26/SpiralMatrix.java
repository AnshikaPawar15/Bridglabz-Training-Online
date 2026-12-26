
import java.util.Scanner;
import java.util.ArrayList;

public class SpiralMatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = 3;
        int cols = 3;

        int[][] arr = new int[rows][cols];

        System.out.println("Enter 9 elements:");

        // Taking matrix input
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;

        ArrayList<Integer> result = new ArrayList<>();

        while (top <= bottom && left <= right) {

            // 1. Traverse top row (left to right)
            for (int i = left; i <= right; i++) {
                result.add(arr[top][i]);
            }
            top++;

            // 2. Traverse right column (top to bottom)
            for (int i = top; i <= bottom; i++) {
                result.add(arr[i][right]);
            }
            right--;

            // 3. Traverse bottom row (right to left)
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(arr[bottom][i]);
                }
                bottom--;
            }

            // 4. Traverse left column (bottom to top)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(arr[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + result);

        sc.close();
    }
}
