package Day1;

import java.util.Scanner;

public class EvenOdd {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        if(n%2==0)
        {
            System.out.println("even");
        }
        else {
            System.out.print("odd");
        }

    }
}
