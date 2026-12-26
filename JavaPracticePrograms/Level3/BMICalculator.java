import java.util.Scanner;
public class BMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Weight (kg): "); double w = sc.nextDouble();
        System.out.print("Height (cm): "); double hCm = sc.nextDouble();
        double hM = hCm / 100.0;
        double bmi = w / (hM * hM);
        String status = bmi < 18.5 ? "Underweight" : bmi < 25 ? "Normal" : bmi < 30 ? "Overweight" : "Obese";
        System.out.println("BMI: " + bmi);
        System.out.println("Weight Status: " + status);
        sc.close();
    }
}
