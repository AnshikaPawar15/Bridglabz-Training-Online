public class GridRow {
    public static void main(String[] args) {

        int arr[][] = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        int rows = 3;
        int cols = 3;

        int zeroRow[] = new int[rows];
        int zeroCol[] = new int[cols];

        // Pass 1: Find original zeros
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (arr[i][j] == 0) {
                    zeroRow[i] = 1;
                    zeroCol[j] = 1;
                }
            }
        }

        // Pass 2: Make required rows and columns zero
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (zeroRow[i] == 1 || zeroCol[j] == 1) {
                    arr[i][j] = 0;
                }
            }
        }

        // Print updated matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}