import java.util.Scanner;
public class BMICalculator2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();
        double[][] personData = new double[n][3];
        String[] weightStatus = new String[n];

        for (int i = 0; i < n; i++) {
            double w, h;
            while (true) {
                System.out.print("Person " + (i + 1) + " weight (kg): ");
                w = sc.nextDouble();
                System.out.print("Person " + (i + 1) + " height (m): ");
                h = sc.nextDouble();
                if (w > 0 && h > 0) break;
                System.out.println("Enter positive values.");
            }
            personData[i][0] = w;
            personData[i][1] = h;
            double bmi = w / (h * h);
            personData[i][2] = bmi;
            if (bmi < 18.5) weightStatus[i] = "Underweight";
            else if (bmi < 25) weightStatus[i] = "Normal";
            else if (bmi < 30) weightStatus[i] = "Overweight";
            else weightStatus[i] = "Obese";
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Height: " + personData[i][1] + ", Weight: " + personData[i][0] + ", BMI: " + personData[i][2] + ", Status: " + weightStatus[i]);
        }
        sc.close();
    }
}
