import java.util.*;

public class linkedlist {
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
    
    public void add (int idx,int data){
        if(idx == 0){
            addFirst(data);
            return;
        }
      Node newNode = new Node(data);
      size++;
      Node temp = head;
      int i =0;

        while(i<idx-1){
            temp = temp.next;
            i++;

        }
        // i = idx-1; temp -> prev
        newNode .next = temp.next;
        temp.next = newNode;



      
    }
    public int removeFirst(){
        if(size == 0){
            System.out.println("Linked list is empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val; 
    }
    public int removeLast(){
        if(size==0){
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size =0;
            return val;
        }
        // Find the second last node : index size-2
        Node prev = head;
        for(int i = 0;i<size-2;i++){
            prev  = prev.next;
        }
        int val = prev.next.data;//tail.data
        prev.next = null;
        tail = prev ;
        size--;
        return val;
    }
    public int itrsearch(int key){
        Node temp = head;
        int i = 0;
        while(temp!= null){
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1; // Key not found
    } 
    public int helper(Node head,int key){//O(n)
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
            int idx = helper(head.next,key);//mtlb agla node check kro
                if(idx == -1){//yha mtlb key nhi mila
                    return -1;
                }
                return idx+1;

    }
    public int recSearch(int key){
        return helper(head,key);
    }
    public void reverse(){
    Node prev = null;
    Node curr = head;
    Node next;
    
    tail = head; // Original head new tail banega

    while(curr != null){
        next = curr.next;// Store next node
        curr.next = prev;// Reverse the link
        prev = curr;// Move prev and curr one step forward
        curr = next;// Move to the next node
    }

    head = prev;// New head is the last non-null node
}
    public void deleteNthfromEnd(int n){//O(n) 
        //calculate size
        int sz = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            sz++;
        }
        if(n==sz){//n==size mtlb head ko remove krna h
            head = head.next;//removeFirst
            return ;
        }
        //sz-n //overall size-n mtlb jo node remove krna h usse ek piche wale node pe h
        int i = 1;//1st node pe h
        int iToFind = sz-n;                    //sz-n mtlb jo node remove krna h usse ek piche wale node pe h
        Node prev = head;                           //prev ko ek piche wale node pe rkha h
        while(i<iToFind){                             //loop chla k prev ko ek piche wale node pe le gya h
           prev = prev.next;                                //prev ko ek piche wale node pe le gya h
           i++; 
        }
        prev.next = prev.next.next;                                //prev.next ko skip krke agle node pe point krdia h
        return ;
    }
    //Slow fast apporoach
        public Node findMid(Node head){
            Node  slow = head;
            Node fast = head;
            while(fast!=null&& fast.next==null){
                slow = slow.next;//+1
                fast = fast.next.next;//+2
            }
            return slow;//slow is my midnode
        }
        //check ll is a palindrome
        public boolean checkPalindrome(){
            if(head == null ||head.next ==null ){
                return true;
            }
           // step 1 - find mid
           Node midNode = findMid(head);

           //step 2 - reverse 2nd half
           Node prev = null;
           Node curr = midNode;
           Node next;
           while(curr!=null){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
           }
           Node right = prev ;//right half ka don 
           Node left = head ;// left ka don


           //step 3 - compare left half & right half
           while(right!=null){
            if(left.data!= right.data){
                return false;
            }
            left = left.next;//left half ka don
            right = right.next;//right half ka don

           }
           return true;

        }
    public static void main(String args[]){
        linkedlist ll = new linkedlist();
        
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addLast(5);
        ll.addLast(1);

        ll.print();//1->2->2->1
        System.out.println(ll.checkPalindrome());
       // ll.add(2, 25); // Adding 25 at index 2
        
        //System.out.println(ll.recSearch(40));
       // System.out.println(ll.recSearch(28));
       // System.out.println("Size of the linked list: " + size);
    //     ll. removeFirst();
    //     ll.print();
    //     ll.removeLast();
    //     ll.print();
    //     System.out.println("Size of the linked list: " + size);
    // 
    }
       
}
