


class Node{
  int val;
  Node next;
  Node prev;
}
public class ques8 {
    public static void addEnd(Node head, int value) {

    Node n1 = new Node();
    n1.val = value;
    n1.next = null;

    if (head == null) {
        return;
    }

    Node temp = head;

   
    while (temp.next != null) {
        temp = temp.next;
    }


    temp.next = n1;
    n1.prev = temp;
}
    public static boolean isPalindrome(Node head) {  //check pallindrome

    if (head == null || head.next == null) {
        return true;
    }

    Node left = head;
    Node right = head;

    
    while (right.next != null) {
        right = right.next;
    }
    while (left != right && left.prev != right) {

        if (left.val != right.val) {
            return false;
        }

        left = left.next;
        right = right.prev;
    }

    return true;
}
    public static void print(Node head) {  //print forward
    Node temp = head;

    while (temp != null) {
        System.out.print(temp.val + " ");
        temp = temp.next;
    }
    System.out.println();
}

    public static void main(String[] args) {
      Node head=new Node();
      head.val=1;
      addEnd(head, 2);
      addEnd(head, 3);
      addEnd(head, 2);
      addEnd(head, 1);
      print(head);
     boolean ans=isPalindrome(head);
     System.out.println(ans);
     
        
    }
}
