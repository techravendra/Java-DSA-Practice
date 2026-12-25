public class using_linkedList_Queue {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Queue {
        static Node head = null; // Queue ka front
        static Node tail = null; // Queue ka rear

        public static boolean isEmpty() {
            return head == null; // Head null hai toh queue mein koi element nahi
        }

        public static void add(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                // Queue empty hai, naya node head aur tail dono banega
                head = tail = newNode;
                return;
            }

            // Naye node ko rear par jodo aur tail update karo
            tail.next = newNode;
            tail = newNode;
        }

        public static int remove() {
            if (isEmpty()) {
                System.out.println("empty queue");
                return -1;
            }

            int front = head.data; // Front element save karo

            if (tail == head) {
                // Sirf ek element hai, remove karne par queue empty ho jayegi
                tail = head = null;
            } else {
                // Front node hatao; agla node naya front hoga
                head = head.next;
            }

            return front;
        }

        public static int peek() {
            if (isEmpty()) {
                System.out.println("empty queue");
                return -1;
            }

            return head.data; // Front element dekho, remove mat karo
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        // Semicolon yahan nahi lagana; warna loop ka body empty ho jayega
        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}