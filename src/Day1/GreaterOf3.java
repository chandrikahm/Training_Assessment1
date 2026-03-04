package Day1;
import java.util.Scanner;
public class GreaterOf3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Third number:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a > b && a > c) {
            System.out.print(a + "is greater");
        } else if (b > a && b > c) {
            System.out.print(b + "is greater");
        } else {
            System.out.print(c + "is greater");
        }
    }
}
