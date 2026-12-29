
public class BorderSum {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        int borderSum = 0;
        int interiorSum = 0;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 4; j++) {

                if (i == 0 || i == 2 || j == 0 || j == 3) {
                    borderSum = borderSum + arr[i][j];
                }
                else {
                    interiorSum = interiorSum + arr[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum: " + interiorSum);
    }
}
