package ass1;

public class LinkedList {
//     4th Question
    // Node class to represent each element of the linked list
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public LinkedList() {
        head = null;
    }

    // Method to add a node at the end of the list
    public void append(int data) {
        Node newNode = new Node(data);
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

    // Method to print the list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Recursive method to reverse the linked list
    public Node reverseList(Node node) {
        // Base case: If the list is empty or has only one element
        if (node == null || node.next == null) {
            return node;
        }

        // Recursive case: Reverse the rest of the list
        Node reversedListHead = reverseList(node.next);

        // After the rest is reversed, adjust the pointers
        node.next.next = node;  // Make the next node point to the current node
        node.next = null;       // Set the current node's next to null (end of the list)

        return reversedListHead;
    }

    // Utility method to start the recursive reversal
    public void reverse() {
        head = reverseList(head);
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        
        // Creating the linked list: 1 -> 2 -> 3 -> 4 -> 5
        list.append(1);
        list.append(2);
        list.append(3);
        list.append(4);
        list.append(5);

        System.out.print("Original List: ");
        list.printList();

        // Reverse the list using recursion
        list.reverse();

        System.out.print("Reversed List: ");
        list.printList();
    }
}
