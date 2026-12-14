

class Node{
  int val;
  Node next;
  Node prev;
}
public class ques1 {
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
public static void reversePrint(Node head) {  //print reverse
    Node temp=head;
    while(temp.next!=null){
        temp=temp.next;
    }
    Node tail=temp;
    temp = tail;
    while(temp!=null){
        System.out.print(temp.val+" ");
        temp=temp.prev;
    }
   System.out.println();
}
public static Node addbeg(Node head,int value){  //add at beginning
    Node n2=new Node();
    n2.val=value;


    n2.next=head;
    n2.prev=null;

   if(head!=null){
    head.prev=n2;
   }
    return n2;

}

public static Node addLast(Node head,int value){  //add at last
    

    Node n2 = new Node();
    n2.val = value;
    n2.next = null;

    if (head == null) {
        n2.prev = null;
        return n2;
    }

    Node temp = head;

    while (temp.next != null) {
        temp = temp.next;
    }

    temp.next = n2;
    n2.prev = temp;

    return head;

}
    public static void main(String[] args) {
        Node head=createDLL();
          print(head);
        reversePrint(head);

        Node temp=addbeg(head, 6);
        print(temp);

        Node last=addLast(head, 999);
        print(last);
    }
}
