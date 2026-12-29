
/*public class UniqueOverlap {
    public static void main(String[] args) {

        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        int i = 0;
        int j = 0;

        System.out.print("Unique Shared Codes: [");

        boolean first = true;

        while (i < a.length && j < b.length) {

            if (a[i] == b[j]) {

                if (!first) {
                    System.out.print(", ");
                }

                System.out.print(a[i]);
                first = false;

                int value = a[i];

                while (i < a.length && a[i] == value) {
                    i++;
                }

                while (j < b.length && b[j] == value) {
                    j++;
                }
            }
            else if (a[i] < b[j]) {
                i++;
            }
            else {
                j++;
            }
        }

        System.out.println("]");
    }
}
*/

/*Scenario

public class UniqueOverlap {
    public static void main(String[] args) {

        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        System.out.print("Unique Shared Codes: ");

        for (int i = 0; i < a.length; i++) {

            for (int j = 0; j < b.length; j++) {

                if (a[i] == b[j]) {

                    // Check previous elements to avoid duplicates
                    if (i == 0 || a[i] != a[i - 1]) {
                        System.out.print(a[i] + " ");
                    }

                    break;
                }
            }
        }
    }
}
 */



import java.util.ArrayList;

public class UniqueOverlap {
    public static void main(String[] args) {

        int[] A = {10, 20, 30, 50, 50};
        int[] B = {20, 30, 30, 40, 50};

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < A.length && j < B.length) {

            if (A[i] < B[j]) {
                i++;
            }
            else if (A[i] > B[j]) {
                j++;
            }
            else {
                if (!result.contains(A[i])) {
                    result.add(A[i]);
                }

                i++;
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + result);
    }
}
