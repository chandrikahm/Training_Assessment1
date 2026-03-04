package DAY3;
import java.util.Scanner;
public class Square {
    static int Square(int n)
    {
        return n*n;//function returning sum of two numbers
    }
    static void main(String[] args) {
        Square ob=new Square();
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(ob.Square(n));
        System.out.println(ob.Square(n));
    }
}
