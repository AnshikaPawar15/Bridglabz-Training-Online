import java.util.Scanner;
public class DigitFrequencyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int temp = number, count = 0;
        while (temp != 0) { count++; temp /= 10; }
        if (count == 0) count = 1;

        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        int[] freq = new int[10];
        for (int i = 0; i < count; i++) freq[digits[i]]++;

        for (int d = 0; d < 10; d++) {
            if (freq[d] > 0) System.out.println("Digit " + d + " occurs " + freq[d] + " times");
        }
        sc.close();
    }
}
