import java.util.Scanner;
public class StudentGrades2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[][] marks = new int[n][3];
        double[] percentage = new double[n];
        String[] grade = new String[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                while (true) {
                    System.out.print("Student " + (i + 1) + " subject " + (j + 1) + " marks: ");
                    int m = sc.nextInt();
                    if (m >= 0) { marks[i][j] = m; break; }
                    System.out.println("Enter positive value.");
                }
            }
            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            if (percentage[i] >= 90) grade[i] = "A";
            else if (percentage[i] >= 80) grade[i] = "B";
            else if (percentage[i] >= 70) grade[i] = "C";
            else if (percentage[i] >= 60) grade[i] = "D";
            else if (percentage[i] >= 50) grade[i] = "E";
            else grade[i] = "F";
            System.out.println("Student " + (i + 1) + " Percentage: " + percentage[i] + ", Grade: " + grade[i]);
        }
        sc.close();
    }
}
