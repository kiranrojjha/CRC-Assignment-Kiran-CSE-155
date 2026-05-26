class Test {

    int x = 5;
}

public class CallByReference {

    static void change(Test t) {
        t.x = t.x + 10;
    }

    public static void main(String[] args) {

        Test t = new Test();

        change(t);

        System.out.println("Value after function call: " + t.x);
    }
}