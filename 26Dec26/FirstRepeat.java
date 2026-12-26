import java.util.*;

public class FirstRepeat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean found = false;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (a[i] == a[j]) {

                    System.out.println("First Repeat Found: " + a[i]);
                    System.out.println("Position: " + (i + 1));

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No Repeated Element");
        }

        sc.close();
    }
}