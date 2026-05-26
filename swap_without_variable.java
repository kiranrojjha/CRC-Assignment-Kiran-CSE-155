

import java.util.Scanner;

public class swap_without_variable {
    public static void main(String[] args) {
        int a , b ;
    Scanner sc = new Scanner(System.in);
 
        System.out.println("Before swapping");      
        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();
      a=a+b;
      b=a-b;
      a=a-b;

       System.out.println("After swapping");
        System.out.println("First number is: " + a);
        System.out.println("Second number is: " + b);
    sc.close();
    
    }
    
}
