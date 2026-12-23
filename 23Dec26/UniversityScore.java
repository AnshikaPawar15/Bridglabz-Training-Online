import java.util.Scanner;

public class UniversityScore {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Subject 1 marks: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Subject 2 marks: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Subject 3 marks: ");
        int m3 = sc.nextInt();

        // Calculate percentage
        int total = m1 + m2 + m3;

        double percentage = (total / 300.0) * 100;

        // Convert to 10-point score
        double score = percentage / 10.0;

        String standing;

        // Check subject floor first
        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        }

        // Check distinction
        else if (score >= 8.5 && m1 >= 50 &&
                 m2 >= 50 && m3 >= 50) {

            standing = "First Division with Distinction";
        }

        else if (score >= 6.0) {
            standing = "First Division";
        }

        else if (score >= 4.0) {
            standing = "Pass";
        }

        else {
            standing = "Fail";
        }

        // Display result
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.printf("Score: %.2f/10\n", score);
        System.out.println("Standing: " + standing);

        sc.close();
    }
}