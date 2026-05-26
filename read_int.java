
import java.util.Scanner;

public class read_int {
    public static void main (String[] ars)
    {
        int a;
        float b;
        char c;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        a = sc.nextInt();

        System.out.print("Enter a float: ");
        b = sc.nextFloat();

        System.out.print("Enter a character: ");
        c = sc.next().charAt(0);

        System.out.println("Integer is: " + a);
        System.out.println("Float is: " + b);
        System.out.println("Character is: " + c);
        sc.close();
    }
}
