import java.util.Scanner;

public class Interest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal Amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double r = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        double t = sc.nextDouble();

        // Simple Interest
        double si = (p * r * t) / 100;

        // Compound Interest
        double amount = p * Math.pow((1 + r / 100), t);
        double ci = amount - p;

        System.out.println("Simple Interest is: " + si);
        System.out.println("Compound Interest is: " + ci);

        sc.close();
    }
}
