package Day53;

public class ProblemsLinkedList2 {
    public static Node reverse(Node head){
        if(head.next==null) return head;
        Node newHead = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    static void display(Node head){
        while(head!=null){
            System.out.print(head.data + " ");
            head = head.next;
        }
    }
    static void displayRev(Node head){
        if(head==null) return;
        displayRev(head.next);
        System.out.print(head.data + " ");
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
//        display(a);
//         a = reverse(a);
//        System.out.println();
//        display(a);
//        displayRev(a);
    }
}
