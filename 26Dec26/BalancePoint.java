import java.util.*;

public class BalancePoint {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[6];

        System.out.println("Enter 6 crate weights:");

        for (int i = 0; i < 6; i++) {
            a[i] = sc.nextInt();
        }

        int total = 0;

        // Calculate total sum
        for (int i = 0; i < 6; i++) {
            total = total + a[i];
        }

        int left = 0;
        boolean found = false;

        // Check balance point
        for (int i = 0; i < 6; i++) {

            int right = total - left - a[i];

            if (left == right) {
                System.out.println("Balance Point: Slot " + (i + 1) +
                        " (Weight: " + a[i] + ")");
                found = true;
                break;
            }

            left = left + a[i];
        }

        if (found == false) {
            System.out.println("No Balance Point");
        }

        sc.close();
    }
}