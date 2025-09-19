package ass1;

public class LinkedListApplications {
// 2nd Question
    // **Sparse Matrix Implementation using Linked List**
    static class SparseMatrix {
        static class Node {
            int row, col, value;
            Node next;

            Node(int row, int col, int value) {
                this.row = row;
                this.col = col;
                this.value = value;
                this.next = null;
            }
        }

        private Node head;

        public SparseMatrix() {
            head = null;
        }

        // Insert a non-zero element in the sparse matrix
        public void insert(int row, int col, int value) {
            if (value != 0) {
                Node newNode = new Node(row, col, value);
                if (head == null) {
                    head = newNode;
                } else {
                    Node temp = head;
                    while (temp.next != null) {
                        temp = temp.next;
                    }
                    temp.next = newNode;
                }
            }
        }

        // Print the sparse matrix
        public void printMatrix() {
            Node temp = head;
            while (temp != null) {
                System.out.println("Row: " + temp.row + ", Col: " + temp.col + ", Value: " + temp.value);
                temp = temp.next;
            }
        }
    }

    // **Stack Implementation using Linked List**
    static class Stack {
        private Node top;

        static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        public Stack() {
            top = null;
        }

        // Push operation
        public void push(int data) {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
        }

        // Pop operation
        public int pop() {
            if (top == null) {
                System.out.println("Stack is empty");
                return -1;  // Return -1 if stack is empty
            }
            int value = top.data;
            top = top.next;
            return value;
        }

        // Peek operation
        public int peek() {
            if (top != null) {
                return top.data;
            }
            return -1;  // Return -1 if stack is empty
        }

        public boolean isEmpty() {
            return top == null;
        }
    }

    // **Queue Implementation using Linked List**
    static class Queue {
        private Node front, rear;

        static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        public Queue() {
            front = rear = null;
        }

        // Enqueue operation
        public void enqueue(int data) {
            Node newNode = new Node(data);
            if (rear == null) {
                front = rear = newNode;
                return;
            }
            rear.next = newNode;
            rear = newNode;
        }

        // Dequeue operation
        public int dequeue() {
            if (front == null) {
                System.out.println("Queue is empty");
                return -1;  // Return -1 if queue is empty
            }
            int value = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return value;
        }

        // Peek operation
        public int peek() {
            if (front != null) {
                return front.data;
            }
            return -1;  // Return -1 if queue is empty
        }

        public boolean isEmpty() {
            return front == null;
        }
    }

    // **Priority Queue Implementation using Linked List**
    static class PriorityQueue {
        private Node front;

        static class Node {
            int data, priority;
            Node next;

            Node(int data, int priority) {
                this.data = data;
                this.priority = priority;
                this.next = null;
            }
        }

        public PriorityQueue() {
            front = null;
        }

        // Enqueue operation based on priority
        public void enqueue(int data, int priority) {
            Node newNode = new Node(data, priority);
            if (front == null || front.priority < priority) {
                newNode.next = front;
                front = newNode;
            } else {
                Node temp = front;
                while (temp.next != null && temp.next.priority >= priority) {
                    temp = temp.next;
                }
                newNode.next = temp.next;
                temp.next = newNode;
            }
        }

        // Dequeue operation
        public int dequeue() {
            if (front == null) {
                System.out.println("Priority Queue is empty");
                return -1;  // Return -1 if queue is empty
            }
            int value = front.data;
            front = front.next;
            return value;
        }

        // Peek operation
        public int peek() {
            if (front != null) {
                return front.data;
            }
            return -1;  // Return -1 if queue is empty
        }
    }

    // **Double Ended Queue (Deque) Implementation using Linked List**
    static class Deque {
        private Node front, rear;

        static class Node {
            int data;
            Node next, prev;

            Node(int data) {
                this.data = data;
                this.next = this.prev = null;
            }
        }

        public Deque() {
            front = rear = null;
        }

        // Add element to the front
        public void addFront(int data) {
            Node newNode = new Node(data);
            if (front == null) {
                front = rear = newNode;
            } else {
                newNode.next = front;
                front.prev = newNode;
                front = newNode;
            }
        }

        // Add element to the rear
        public void addRear(int data) {
            Node newNode = new Node(data);
            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                newNode.prev = rear;
                rear = newNode;
            }
        }

        // Remove element from the front
        public int removeFront() {
            if (front == null) {
                System.out.println("Deque is empty");
                return -1;  // Return -1 if deque is empty
            }
            int value = front.data;
            front = front.next;
            if (front != null) {
                front.prev = null;
            }
            return value;
        }

        // Remove element from the rear
        public int removeRear() {
            if (rear == null) {
                System.out.println("Deque is empty");
                return -1;  // Return -1 if deque is empty
            }
            int value = rear.data;
            rear = rear.prev;
            if (rear != null) {
                rear.next = null;
            }
            return value;
        }

        // Peek front
        public int peekFront() {
            if (front != null) {
                return front.data;
            }
            return -1;  // Return -1 if deque is empty
        }

        // Peek rear
        public int peekRear() {
            if (rear != null) {
                return rear.data;
            }
            return -1;  // Return -1 if deque is empty
        }
    }

    public static void main(String[] args) {
        // Demonstrate Sparse Matrix
        SparseMatrix sparseMatrix = new SparseMatrix();
        sparseMatrix.insert(0, 0, 5);
        sparseMatrix.insert(2, 3, 8);
        sparseMatrix.insert(3, 1, 7);
        System.out.println("Sparse Matrix:");
        sparseMatrix.printMatrix();

        // Demonstrate Stack
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("\nStack:");
        System.out.println("Top element: " + stack.peek());
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Top element after pop: " + stack.peek());

        // Demonstrate Queue
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("\nQueue:");
        System.out.println("Front element: " + queue.peek());
        System.out.println("Dequeued element: " + queue.dequeue());
        System.out.println("Front element after dequeue: " + queue.peek());

        // Demonstrate Priority Queue
        PriorityQueue pq = new PriorityQueue();
        pq.enqueue(10, 1);
        pq.enqueue(20, 3);
        pq.enqueue(30, 2);
        System.out.println("\nPriority Queue:");
        System.out.println("Dequeued element: " + pq.dequeue());
        System.out.println("Peek element: " + pq.peek());

        // Demonstrate Deque
        Deque deque = new Deque();
        deque.addFront(10);
        deque.addRear(20);
        deque.addFront(30);
        System.out.println("\nDeque:");
        System.out.println("Front element: " + deque.peekFront());
        System.out.println("Rear element: " + deque.peekRear());
        System.out.println("Removed from front: " + deque.removeFront());
        System.out.println("Removed from rear: " + deque.removeRear());
    }
}
