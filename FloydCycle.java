class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class FloydCycle {

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head;

        Node slow = head;
        Node fast = head;

        int loop = 0;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                loop = 1;
                break;
            }
        }

        if (loop == 1) {
            System.out.println("Loop detected");
        }
        else {
            System.out.println("No loop detected");
        }
    }
}