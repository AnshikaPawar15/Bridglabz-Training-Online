import java.util.Scanner;
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter salary: "); double salary = sc.nextDouble();
        System.out.print("Enter years of service: "); int years = sc.nextInt();
        System.out.println("Bonus amount: " + (years > 5 ? salary * 0.05 : 0));
        sc.close();
    }
}
