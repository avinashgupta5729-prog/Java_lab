
class Node {
    int value;
    Node next;
}

public class ques9 {
    public static Node create(int i, int n) {

        if (i > n) {
            return null;
        }

        Node temp = new Node();
        temp.value = i;
        temp.next = create(i + 1, n);

        return temp;
    }

    public static void print(Node head) {

        if (head == null) {
            return;
        }

        System.out.print(head.value + " ");
        print(head.next);
    }

    public static Node findMiddle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {

        Node head = create(1, 5);

        System.out.println("Linked List:");
        print(head);

        Node middle = findMiddle(head);

        System.out.println("\nMiddle Element: " + middle.value);
    }
}
