import java.util.Scanner;
public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Physics: "); double p = sc.nextDouble();
        System.out.print("Chemistry: "); double c = sc.nextDouble();
        System.out.print("Maths: "); double m = sc.nextDouble();
        double perc = (p + c + m) / 3.0;
        String grade, remark;
        if (perc >= 90) { grade = "A"; remark = "Excellent"; }
        else if (perc >= 80) { grade = "B"; remark = "Very Good"; }
        else if (perc >= 70) { grade = "C"; remark = "Good"; }
        else if (perc >= 60) { grade = "D"; remark = "Average"; }
        else if (perc >= 50) { grade = "E"; remark = "Below Average"; }
        else { grade = "F"; remark = "Fail"; }
        System.out.println("Average Mark: " + perc);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remark);
        sc.close();
    }
}
