import java.util.Scanner;

public class StringCopy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str1 = sc.nextLine();

        String str2 = str1;

        System.out.println("Copied string is: " + str2);

        sc.close();
    }
}