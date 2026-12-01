package Day51;

public class LinkedList2 {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static class linkedList{
        Node head = null;
        Node tail = null;

        void insertAtEnd(int val){
            Node temp = new Node(val);
            if(head==null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }

        void insertAtStart(int val){
            Node temp = new Node(val);
            if(head==null){
                head = tail = temp;
            }
            else{
                temp.next = head;
                head = temp;
            }
        }

        void insertAtIdx(int idx, int val){
            Node temp = new Node(val);
            for(int i=size(); i >= 0; i--){
                if(i == idx){
                    temp.next = head.next;
                }
                if(i == idx-1){
                    head.next = temp;
                }
            }
        }

        void insertAt(int idx, int val){
            Node t = new Node(val);
            Node temp = head;
            if(idx==size()){
                insertAtEnd(val);
                return;
            }
            else if(idx==0){
                insertAtStart(val);
                return;
            }
            else if(idx<0 || idx > size()){
                System.out.println("Wrong index");
                return;
            }
            for(int i=1; i<= idx-1;i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
        }

        void deleteAtIndex(int idx){
            if(idx == 0){
                head = head.next;
                return;
            }
            Node temp = head;
            if(idx < 0 || idx >= size()){
                System.out.println("Wrong index");
                return;
            }
            for(int i = 0; i < idx-1;i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            if(idx == size()-1) tail = temp;
        }

        void getElement(int idx){
            Node temp = head;
            if(idx < 0 || idx >= size()){
                System.out.println("Wrong index");
                return;
            }
            for(int i = 0; i < idx;i++){
                temp = temp.next;
            }
            System.out.println("Element at index " + idx + " is " + temp.data);
        }

        void insertAtLast(Node head, int val){
            Node t = new Node(val);
            Node temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            System.out.println(temp.next);
            temp.next = t;
            System.out.println(temp.next.data);
            System.out.println(t.data);
        }

        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        int size(){
            Node temp = head;
            int count = 0;
            while(temp!=null){
                count++;
                temp = temp.next;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        linkedList ll = new linkedList();
        Node head = new Node(1);
        ll.insertAtEnd(2);
        ll.insertAtEnd(3);
        ll.insertAtEnd(4);
        ll.display();
//        ll.insertAtStart(0);
//        ll.insertAtStart(1);
//        ll.insertAtIdx(1, 7);
//        ll.display();
//        ll.insertAtIdx(2, 8);
//        ll.display();
//        ll.insertAtIdx(3, 9);
//        ll.display();
        ll.insertAt(1, 7);
//        ll.display();
        ll.insertAt(2, 8);
//        ll.display();
        ll.insertAt(3, 9);
        ll.display();
//        System.out.println(ll.size());
        ll.getElement(6);
        ll.insertAtLast(head, 9);
        ll.display();
        ll.deleteAtIndex(5);
        ll.display();

    }
}
