import java.util.Scanner;

public class ArmstrongFunction {

    static void armstrong(int n) {

        int sum = 0;
        int temp = n;

        while (n > 0) {

            int rem = n % 10;
            sum = sum + (rem * rem * rem);
            n = n / 10;
        }

        if (sum == temp) {
            System.out.println("Armstrong Number");
        }
        else {
            System.out.println("Not Armstrong Number");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        armstrong(n);

        sc.close();
    }
}