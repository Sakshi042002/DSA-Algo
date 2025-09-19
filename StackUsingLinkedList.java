package ass1;

public class StackUsingLinkedList {
//    Question 5
    // Node class to represent each element in the stack (linked list)
    static class Node {
        int data;
        Node next;

        // Constructor to initialize a node with data
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; // top of the stack (head of the linked list)

    public StackUsingLinkedList() {
        top = null; // Initially, the stack is empty
    }

    // Push an element onto the stack
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top; // Point the new node to the current top of the stack
        top = newNode; // Update top to the new node
        System.out.println(data + " pushed to stack");
    }

    // Pop an element from the stack
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1; // Return a sentinel value for empty stack
        }
        int poppedValue = top.data; // Get the value at the top of the stack
        top = top.next; // Move the top pointer to the next element
        return poppedValue;
    }

    // Peek the top element of the stack (without removing it)
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1; // Return a sentinel value for empty stack
        }
        return top.data; // Return the data at the top of the stack
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null; // If top is null, the stack is empty
    }

    // Method to print the stack elements
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        Node temp = top;
        System.out.print("Stack elements: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        StackUsingLinkedList stack = new StackUsingLinkedList();

        // Testing the stack implementation
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        stack.printStack(); // Stack elements: 30 20 10

        System.out.println("Top element: " + stack.peek()); // Top element: 30

        System.out.println("Popped element: " + stack.pop()); // Popped element: 30
        stack.printStack(); // Stack elements: 20 10

        System.out.println("Popped element: " + stack.pop()); // Popped element: 20
        stack.printStack(); // Stack elements: 10

        System.out.println("Popped element: " + stack.pop()); // Popped element: 10
        stack.printStack(); // Stack is empty

        System.out.println("Popped element: " + stack.pop()); // Stack is empty
    }
}
