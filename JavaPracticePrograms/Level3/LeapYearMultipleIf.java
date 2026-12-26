import java.util.Scanner;
public class LeapYearMultipleIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year (>= 1582): ");
        int year = sc.nextInt();
        if (year < 1582) System.out.println("Year must be >= 1582");
        else {
            boolean isLeap = false;
            if (year % 4 == 0) {
                if (year % 100 == 0) { if (year % 400 == 0) isLeap = true; }
                else isLeap = true;
            }
            System.out.println(year + (isLeap ? " is a Leap Year" : " is not a Leap Year"));
        }
        sc.close();
    }
}
