package Day55;

public class DoublyLinkedList {
    public static class Node{
        Node prev;
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static class doublyLinkedList{
        Node prev = null;
        Node head = null;
        Node next = null;

        void insertAtStart(Node head, int data){
            Node t = new Node(data);
            if(head!=null){
                t.next = head;
                head.prev = t;
            }
            head = t;
        }
        void display(Node head){
            Node temp  = head;
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
    public static Node insertAtHead(Node head, int x){
        Node t = new Node(x);
        t.next = head;
        head.prev = t;
        head = t;
        return head;
    }
    public static Node insertAtTail(Node tail, int x){
        Node t = new Node(x);
        tail.next = t;
        t.prev = tail;
        tail = t;
        return tail;
    }
    public static void insertAtAny(Node head, int idx, int x){
        Node temp = head;
        Node t = new Node(x);
        for(int i=1; i<=idx-1; i++){
            temp = temp.next;
        }
        temp.next.prev = t;
        t.prev = temp;
        t.next = temp.next;
        temp.next = t;
    }
    public static void display(Node head){
        Node temp  = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void displayRev(Node tail){
        Node temp  = tail;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        Node Next = null;
        while(curr!=null){
            Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }
        return prev;
    }
    public static void displayRandom(Node random){
        Node temp1  = random;
        while(temp1.prev!=null){
            temp1 = temp1.prev;
        }
        while(temp1!=null){
            System.out.print(temp1.data + " ");
            temp1 = temp1.next;
        }
        System.out.println();
    }
    public static void main(String[] args){
        doublyLinkedList dll = new doublyLinkedList();
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node x = new Node(10);
        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = null;
//        dll.display(a);
//        dll.insertAtStart(a,1);
//        dll.display(a);
//        displayRev(e);
//        displayRandom(d);
        display(a);
//        Node newHead = insertAtHead(a, 1);
//        display(newHead);
//        Node newTail = insertAtTail(e, 1);
//        display(a);
//        displayRev(newTail);
        insertAtAny(a, 2, 25);
        display(a);

    }
}