import java.util.Scanner;
public class YoungestTallestFriends {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Amar age: "); int aAge = sc.nextInt();
        System.out.print("Amar height: "); double aH = sc.nextDouble();
        System.out.print("Akbar age: "); int bAge = sc.nextInt();
        System.out.print("Akbar height: "); double bH = sc.nextDouble();
        System.out.print("Anthony age: "); int cAge = sc.nextInt();
        System.out.print("Anthony height: "); double cH = sc.nextDouble();
        if (aAge <= bAge && aAge <= cAge) System.out.println("Youngest is Amar");
        else if (bAge <= aAge && bAge <= cAge) System.out.println("Youngest is Akbar");
        else System.out.println("Youngest is Anthony");
        if (aH >= bH && aH >= cH) System.out.println("Tallest is Amar");
        else if (bH >= aH && bH >= cH) System.out.println("Tallest is Akbar");
        else System.out.println("Tallest is Anthony");
        sc.close();
    }
}
