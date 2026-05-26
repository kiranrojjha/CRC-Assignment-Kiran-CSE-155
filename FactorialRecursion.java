import java.util.Scanner;

public class FactorialRecursion {

    static int fact(int n) {

        if (n == 0) {
            return 1;
        }

        return n * fact(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int result = fact(n);

        System.out.println("Factorial is: " + result);

        sc.close();
    }
}