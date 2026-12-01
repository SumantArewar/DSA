package Day52;

import Day51.LinkedList2;

public class ProblemsLinkedList {
    //Q. Find nth node from the end
    public static Node findNthNode(Node head, int n){
        int size = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            size++;
        }
        temp = head;
        for(int i=1; i<=size-n; i++){
            temp = temp.next;
        }
        return temp;
    }
    //Q. Find nth node from the end [LeetCode]
    public static Node nthNodeFromEnd(Node head, int n){
        Node slow = head;
        Node fast = head;
        for(int i=0; i<n; i++){
            fast = fast.next;
        }
        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
    //Q. Remove nth node from the end [LeetCode]
    public static Node removeNthNodeFromEnd(Node head, int n){
        Node slow = head;
        Node fast = head;
        for(int i=1; i<=n; i++){
            fast = fast.next;
        }
        if(fast == null) {
            head = head.next;
            return head;
        }
        while(fast.next!=null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }
    // Find the intersection of 2 Linked Lists - Approach 1 (Brute Force) [LeetCode]
    public static Node findIntersection(Node head1, Node head2){
        Node temp1 = head1;
        Node temp2 = head2;
        while(temp1 != null){
            while(temp2 != null){
                if (temp2 == temp1) {
                    return temp1;
                }
                temp2 = temp2.next;
            }
            temp1 = temp1.next;
            temp2 = head2;
        }
        return null;
    }
    // Find the intersection of 2 Linked Lists - Approach 2 [LeetCode]
    public static Node findIntersection2(Node headA, Node headB){
        Node tempA = headA;
        Node tempB = headB;
        int lengthA = 0;
        while(tempA!=null){
            tempA = tempA.next;
            lengthA++;
        }
        int lengthB = 0;
        while(tempB!=null){
            tempB = tempB.next;
            lengthB++;
        }
        tempA = headA;
        tempB = headB;
        if(lengthA>lengthB){
            int steps = lengthA - lengthB;
            for (int i=0; i<steps; i++){
                tempA = tempA.next;
            }
        }
        else{
            int steps = lengthB - lengthA;
            for(int i=0; i<steps; i++){
                tempB = tempB.next;
            }
        }
        while(tempA != tempB){
            tempA = tempA.next;
            tempB = tempB.next;
        }
        return tempA;
    }
    // Find the middle node of the Linked List - 1 Pointer [LeetCode]
    public static Node middleNode(Node head){
        if(head == null) return null;
        if(head.next == null) return head;
        Node temp = head;
        int size = 0;
        while(temp!= null){
            temp = temp.next;
            size++;
        }
        temp = head;
        int middle = size/2;
        if(size%2!=0) middle = (size/2)+1;
        for(int i=1; i<middle; i++){
            temp = temp.next;
        }
        System.out.println(middle);
        return temp;
    }
    // Find the middle node of the Linked List - 2 Pointer [LeetCode]
    public static Node middleNode2(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!= null && fast.next!= null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    // Delete the Middle Node of the Linked List [LeetCode]
    public static Node deleteMiddleNode(Node head){
        if(head == null) return null;
        if(head.next == null) return null;
        if(head.next.next == null) {
            head.next = head.next.next;
            return head;
        }
        Node slow = head;
        Node fast = head;
        while(fast.next.next!= null && fast.next.next.next!= null){
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
    }
    // Delete the Middle Node of the Linked List
    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);
        Node g = new Node(70);
        Node h = new Node(80);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        f.next = g;
//        g.next = h;
//        h.next = e;
//        Node ans = findNthNode(a, 3);
//        System.out.println(ans.data);
//        Node ans2 = nthNodeFromEnd(a, 3);
//        System.out.println(ans2.data);
//        display(a);
//        a = removeNthNodeFromEnd(a,5);
        display(a);
//        Node x = findIntersection(a,f);
//        Node y = findIntersection2(a,f);
//        System.out.println(x.data);
//        System.out.println(y.data);
        Node middle = middleNode(a);
        System.out.println(middle.data);
        Node middle2 = middleNode2(a);
        System.out.println(middle2.data);
        deleteMiddleNode(a);
        display(a);
    }
}
