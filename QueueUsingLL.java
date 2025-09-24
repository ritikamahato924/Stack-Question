import java.util.*;

public class QueueUsingLL{
    // static class Node {
    //     int data;
    //     Node next;

    //     Node(int data) {
    //         this.data = data;
    //         this.next = null;
    //     }
    // }

    // static class Queue{
    //     static Node head = null;
    //     static Node tail = null;

    //     public static boolean isEmpty() {
    //         return head == null && tail == null;
    //     }

    //     //add --> O(1)
    //     public static void add (int data ){
    //         Node newNode = new Node(data);
    //         if(head == null) { // agar ek bhi node nahi hai then my newNode is head & tail
    //             head = tail = newNode;
    //             return;
    //         }
    //         tail.next = newNode; // ek node phle se tha 
    //         tail = newNode;
    //     }

    //     //remove --> O(1)
    //     public static int remove() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return -1;
    //         }
    //         int front = head.data;
    //         //single element
    //         if(head == tail) {
    //             tail = head = null;
    //         } else {
    //             head = head.next;
    //         }
    //         return front;
    //     }

    //     //peek -->O(1S)
    //     public static int peek(){
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return -1;
    //         }
    //         return head.data;
    //     }
    // }

// another ques

    // static class Queue{  // --> Queue using 2 stack
    //     static Stack<Integer> s1 = new Stack<>();
    //     static Stack<Integer> s2 = new Stack<>();

    //     public static boolean isEmpty() {
    //         return s1.isEmpty();
    //     }

    //     //add --> 3 step O(n)
    //     public static void add(int data) {
    //         while(!s1.isEmpty()) {
    //             s2.push(s1.pop());
    //         }

    //         s1.push(data);

    //         while(!s2.isEmpty()) {
    //             s1.push(s2.pop());
    //         }
    //     }

    //     //remove --> O(1)
    //     public static int remove() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return -1;
    //         }

    //         return s1.pop();
    //     }

    //     //peek --> O(1)
    //     public static int peek() {
    //         if(isEmpty()) {
    //             System.out.println("Queue is empty");
    //             return -1;
    //         }

    //         return s1.peek();
    //     }
    // }

//another ques

    static class Stack{ // --> Stack using 2 queues
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        //add or push
        public static void push(int data) {
            if(!q1.isEmpty()) {
                q1.add(data);
            } else {
                q2.add(data);
            }
        }

        //remove or pop
        public static int pop() {
            if(isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            int top = -1;

            //case 1
            if(!q1.isEmpty()) {
                while(!q1.isEmpty()) {
                    top = q1.remove();
                    if(q1.isEmpty()) {
                        break;
                    }
                    q2.add(top);
                }
            } else { //case 2
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    if(q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }

            return top;
        }

        //peek
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            int top = -1;

            //case 1
            if(!q1.isEmpty()) {
                while(!q1.isEmpty()) {
                    top = q1.remove();
                    q2.add(top);
                }
            } else { //case 2
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }

            return top;
        }

    }
    public static void main(String[] args) {
        // Queue q = new Queue();
        // Queue<Integer> q = new LinkedList<>();
        
        // q.add(1);
        // q.add(2);
        // q.add(3);

        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }

    }
}