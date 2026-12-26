public class PascalTriangle {

    public static void main(String[] args) {

        int rows = 5;

        int[][] arr = new int[rows][rows];

        // Outer loop for rows
        for (int i = 0; i < rows; i++) {

            // Inner loop for columns
            for (int j = 0; j <= i; j++) {

                // First and last number is always 1
                if (j == 0 || j == i) {
                    arr[i][j] = 1;
                }

                // Calculate middle numbers
                else {
                    arr[i][j] = arr[i - 1][j - 1]
                              + arr[i - 1][j];
                }

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}