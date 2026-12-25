
public class using_Array_circularQueue  {
    static class Queue{
       static  int arr[];
       static int  size;
       static int  rear;
       static int front;
        // n capacity ka array banate hain; front/rear = -1 ka matlab queue khaali hai.
        Queue(int n){
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }
        // Time O(1): front aur rear dono -1 hon to queue khaali hai.
        public static boolean isEmpty(){//mtlb rear ki value -1 front ki value -1 hai mtlb  hamri queue me ek v value stored nahi hai mtlb hamri queue empty hai

            return rear == -1 && front == -1;
        }
        // Time O(1): next rear index front ke barabar ho to queue full hai.
        public static boolean isFull(){//circular queue full
            return (rear+1)%size == front;
        }
        // Time O(1): naya element circular tareeke se rear par add karo.
        public static void add(int data){
           if(isFull()){// check queue is full
            System.out.print("queue is full");
            return ;
           }
           // Pehla element add karte waqt front ko index 0 par set karo.
           if(front == -1){
            front = 0;
           }
           rear = (rear+1) % size ;
           arr[rear] = data;
        } 
        //remove
        // Time O(1): front wala element return karke queue se remove karo.
        public static int remove(){
            if(isEmpty()){
                System.out.println("empty queue");
                return -1;
            }

            int result  = arr[front]; 
            // Agar ye aakhri element tha, to queue ko dobara empty mark karo.
            if(rear == front){
                rear = front = -1;
            }
            else{
                // Sirf ek baar front aage badhao; modulo se circular wrap hota hai.
                front = (front+1)%size;
            }
            return result;
        }
        //peek
        // Time O(1): front par rakha element bina remove kiye dekho.
        public static int peek(){
            if(isEmpty()){
                System.out.println("empty queue");
                return -1;
                
            }
            return arr[front];// front hai
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue(3); // Capacity 3 ki circular queue banao.
        // 1, 2, 3 queue mein add hote hain; ab queue full hai.
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove()); // 1 remove/print; ab 2, 3 bache hain.
        // Circular wrap-around ke zariye 4 index 0 par add hota hai.
        q.add(4);
         System.out.println(q.remove()); // 2 remove/print; ab 3 bacha hai.
        // 5 add karne par queue ka logical order: 3, 4, 5.
        q.add(5);
        
           
            // Jab tak queue khaali na ho, front element print karke remove karo.
            while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
           }
        
        
    }
    
}
