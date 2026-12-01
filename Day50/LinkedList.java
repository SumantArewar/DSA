package Day50;


public class LinkedList {


    public static void insertAtLast(Node head, int val){
        Node t = new Node(val);
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = t;
    }

    static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    static void displayRecursive(Node head){
        if(head==null) return;
        System.out.print(head.data + " ");
        displayRecursive(head.next);
    }

    static void displayReverse(Node head){
        if(head==null) return;
        displayReverse(head.next);
        System.out.print(head.data + " ");
    }

    static int length(Node temp){
        int count = 0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static void main(String[] args){
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        // 1 -> 2 -> 3 -> 4

        a.next=b;
        b.next=c;
        c.next=d;

//        System.out.println(a.data); // 1
//        System.out.println(b.data); // 2
//        System.out.println(c.data); // 3
//        System.out.println(d.data); // 4

//        System.out.println(a.data); // 1
//        System.out.println(a.next.data); // 2
//        System.out.println(a.next.next.data); // 3
//        System.out.println(a.next.next.next.data); // 4

//        Node temp = a;
//        for(int i=1;i<5;i++){
//            System.out.print(temp.data + " ");
//            temp = temp.next;
//        }
        display(a);
        System.out.println();
        displayRecursive(a);
        System.out.println();
        displayReverse(a);
        System.out.println();
//        System.out.print(length(a));
        display(a);
        System.out.println();
        insertAtLast(a, 88);
        display(a);
    }
}
