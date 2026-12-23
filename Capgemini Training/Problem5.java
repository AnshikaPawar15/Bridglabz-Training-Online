
public class Problem5 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5, 6};

        int n = 6;
        int sum = 0;

        // Find actual sum
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        // Find expected sum
        int total = n * (n + 1) / 2;

        // Find missing number
        int missing = total - sum;

        System.out.println("Missing Number: " + missing);
    }
}
