import java.util.Scanner;

public class MatrixSymmetric {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];

        int flag = 1;

        System.out.println("Enter matrix:");

        for (int i = 0; i < 2; i++) {

            for (int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 2; i++) {

            for (int j = 0; j < 2; j++) {

                if (a[i][j] != a[j][i]) {
                    flag = 0;
                }
            }
        }

        if (flag == 1) {
            System.out.println("Matrix is symmetric");
        }
        else {
            System.out.println("Matrix is not symmetric");
        }

        sc.close();
    }
}