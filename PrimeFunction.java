import java.util.Scanner;

public class PrimeFunction {

    static void prime(int n) {

        int count = 0;

        for (int i = 1; i <= n; i++) {

            if (n % i == 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.println("Prime Number");
        }
        else {
            System.out.println("Not Prime Number");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        prime(n);

        sc.close();
    }
}