
class Node {
    int value;
    Node next;
}

public class ques16 {
    public static Node create() {

        Node n1 = new Node();
        Node n2 = new Node();
        Node n3 = new Node();
        Node n4 = new Node();

        n1.value = 1;
        n2.value = 2;
        n3.value = 3;
        n4.value = 4;

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        
        n4.next = n2;

        return n1;
    }

    public static boolean hasCycle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Node head = create();

        if (hasCycle(head)) {
            System.out.println("Cycle detected");
        } else {
            System.out.println("No cycle");
        }
    }
}
public int cycleLength(ListNode head) {

    ListNode slow = head;
    ListNode fast = head;

    // Find the meeting point
    while (fast != null && fast.next != null) {

        slow = slow.next;
        fast = fast.next.next;

        if (slow == fast) {

            int count = 1;
            ListNode temp = slow.next;

            while (temp != slow) {
                count++;
                temp = temp.next;
            }

            return count;
        }
    }

    return 0;
}


