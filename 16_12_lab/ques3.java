

class Node{
  int val;
  Node next;
  Node prev;
}
public class ques3 {
     static Node createDLL(){  //create a Double linkedlist
        Node head=null;
        Node prev=null;
        for(int i=1;i<=5;i++){
            Node newNode=new Node();
            newNode.val=i*10;
            newNode.next=null;
           newNode.prev=null;
           if(head==null){
            head=newNode;

           }
           if(prev!=null){
            prev.next=newNode;

           }
           newNode.prev=prev;
           prev=newNode;
        }
        return head;
    }
    public static void print(Node head) {  //print forward
    Node temp = head;

    while (temp != null) {
        System.out.print(temp.val + " ");
        temp = temp.next;
    }
    System.out.println();
}
public static Node addAfterKth(Node head, int value, int k) {

    Node n1 = new Node();
    n1.val = value;

  
    if (k == 0) {
        n1.next = head;

        if (head != null) {
            head.prev = n1;
        }
        return n1;
    }
    Node temp = head;
    int c = 1;
    while (c < k && temp != null) {
        temp = temp.next;
        c++;
    }
    if (temp == null) {
        return head;
    }

    n1.next = temp.next;
    n1.prev = temp;

    if (temp.next != null) {
        temp.next.prev = n1;
    }

    temp.next = n1;
    return head;
}
    public static void main(String[] args) {
        Node head=createDLL();
        Node temp=addAfterKth(head, 500,4);
        print(temp);
     
        
    }
}
