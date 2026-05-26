public class CallByValue {

    static void change(int x) {
        x = x + 10;
        System.out.println("Value inside function: " + x);
    }

    public static void main(String[] args) {

        int a = 5;

        change(a);

        System.out.println("Value outside function: " + a);
    }
}