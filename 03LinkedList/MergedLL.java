import java.util.*;
public class MergedLL {
    public static class Node{
        int data;
        Node next;

       public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
       public static Node tail;
       public static int size;

        public void addFirst(int data){
            // Step 1: Create a new node
            Node newNode = new Node(data);
            size++;
            if(head == null){
                head = newNode;
                tail = newNode;
                return;
            }
            // Step 2: Point newNode.next to the current head
                newNode.next = head;
            // Step 3: Update head to the new node
                head = newNode;
            
        }
        public void addLast(int data){
            Node newNode = new Node(data);
            size++;
            if(head == null){
                head = newNode;
                tail = newNode;
                return ;
            }
                tail.next = newNode;
                tail = newNode;
            
        }

        public void print(){//O(n)
            
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data + "-> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    

        //Slow fast apporoach
        public Node getMid(Node head){
            Node  slow = head;
            Node fast = head.next;
            while(fast!=null&& fast.next!=null){
                slow = slow.next;//+1
                fast = fast.next.next;//+2
            }
            return slow;//slow is my mid node
        }
        private Node merge(Node head1,Node head2){
            Node mergedLL = new Node(-1);//dummy node
            Node temp = mergedLL;//pointer
            while(head1 != null && head2 != null){
               if(head1.data<head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
               } else{
                temp.next = head2;
                head2 = head2.next;
                temp= temp.next;
               }
            } 
            while(head1!=null){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }
            while(head2!=null){
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
            return mergedLL.next;

}
        

    public Node mergeSort(Node head){
        //base case
        if(head == null || head.next == null){
            return head;
        }
        //find mid
        Node mid = getMid(head);

        //left and right mergeSort
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);
        //merge
        return merge(newLeft,newRight);

    }
    public void ZigZag(){
        //find mid 
        Node slow  = head;
        Node fast = head.next;
        while(fast!=null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;

        


        //reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;

        while(curr!=null){
            next = curr.next;
            curr.next = prev ;
            prev = curr;
            curr =next;
        }
        Node left = head;
        Node right = prev;
        Node nextL,nextR;


        

        //alt merge -zig-zag merge
        while(left !=null && right != null){
            nextL= left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;

        }
    }
     public static void main(String arg[]){
        MergedLL ll = new MergedLL();//object of class
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        //1 2 3 4 5
        ll.print();
       //ll.head = ll.mergeSort(ll.head);
       ll.ZigZag();
        ll.print();





     }
}