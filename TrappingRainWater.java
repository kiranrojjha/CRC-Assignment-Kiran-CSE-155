import java.util.Scanner;

public class TrappingRainWater {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter height of bars:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int water = 0;

        for (int i = 1; i < n - 1; i++) {

            int left = arr[i];
            int right = arr[i];

            for (int j = 0; j < i; j++) {

                if (arr[j] > left) {
                    left = arr[j];
                }
            }

            for (int j = i + 1; j < n; j++) {

                if (arr[j] > right) {
                    right = arr[j];
                }
            }

            water = water + (Math.min(left, right) - arr[i]);
        }

        System.out.println("Trapped water is: " + water);

        sc.close();
    }
}