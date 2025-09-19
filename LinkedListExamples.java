package ass1;

public class LinkedListExamples {
//  Question 1
    // Singly Linked List Implementation
    static class SinglyLinkedList {
        Node head;

        static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        // Insert a node at the end
        public void insert(int data) {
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

        // Traverse the list
        public void traverse() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }

        // Delete a node
        public void delete(int data) {
            if (head == null) return;

            if (head.data == data) {
                head = head.next;
                return;
            }

            Node temp = head;
            while (temp.next != null && temp.next.data != data) {
                temp = temp.next;
            }
            if (temp.next != null) {
                temp.next = temp.next.next;
            }
        }
    }

    // Doubly Linked List Implementation
    static class DoublyLinkedList {
        DNode head, tail;

        static class DNode {
            int data;
            DNode next, prev;

            DNode(int data) {
                this.data = data;
                this.next = this.prev = null;
            }
        }

        // Insert at the end
        public void insert(int data) {
            DNode newNode = new DNode(data);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Traverse forward
        public void traverseForward() {
            DNode temp = head;
            while (temp != null) {
                System.out.print(temp.data + " <-> ");
                temp = temp.next;
            }
            System.out.println("null");
        }

        // Traverse backward
        public void traverseBackward() {
            DNode temp = tail;
            while (temp != null) {
                System.out.print(temp.data + " <-> ");
                temp = temp.prev;
            }
            System.out.println("null");
        }

        // Delete a node
        public void delete(int data) {
            if (head == null) return;

            if (head.data == data) {
                head = head.next;
                if (head != null) head.prev = null;
                return;
            }

            DNode temp = head;
            while (temp != null && temp.data != data) {
                temp = temp.next;
            }

            if (temp != null) {
                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                }
                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                }
            }
        }
    }

    // Circular Linked List Implementation
    static class CircularLinkedList {
        CircularNode head;

        static class CircularNode {
            int data;
            CircularNode next;

            CircularNode(int data) {
                this.data = data;
                this.next = null;
            }
        }

        // Insert a node
        public void insert(int data) {
            CircularNode newNode = new CircularNode(data);
            if (head == null) {
                head = newNode;
                newNode.next = head;
            } else {
                CircularNode temp = head;
                while (temp.next != head) {
                    temp = temp.next;
                }
                temp.next = newNode;
                newNode.next = head;
            }
        }

        // Traverse the list
        public void traverse() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            CircularNode temp = head;
            do {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            } while (temp != head);
            System.out.println(" (back to head)");
        }

        // Delete a node
        public void delete(int data) {
            if (head == null) return;

            if (head.data == data) {
                if (head.next == head) {
                    head = null;
                } else {
                    CircularNode temp = head;
                    while (temp.next != head) {
                        temp = temp.next;
                    }
                    temp.next = head.next;
                    head = head.next;
                }
                return;
            }

            CircularNode temp = head;
            while (temp.next != head && temp.next.data != data) {
                temp = temp.next;
            }
            if (temp.next != head) {
                temp.next = temp.next.next;
            }
        }
    }

    public static void main(String[] args) {
        // Singly Linked List Operations
        System.out.println("Singly Linked List:");
        SinglyLinkedList singlyLinkedList = new SinglyLinkedList();
        singlyLinkedList.insert(10);
        singlyLinkedList.insert(20);
        singlyLinkedList.insert(30);
        singlyLinkedList.traverse();
        singlyLinkedList.delete(20);
        singlyLinkedList.traverse();

        // Doubly Linked List Operations
        System.out.println("\nDoubly Linked List:");
        DoublyLinkedList doublyLinkedList = new DoublyLinkedList();
        doublyLinkedList.insert(10);
        doublyLinkedList.insert(20);
        doublyLinkedList.insert(30);
        doublyLinkedList.traverseForward();
        doublyLinkedList.traverseBackward();
        doublyLinkedList.delete(20);
        doublyLinkedList.traverseForward();
        
        // Circular Linked List Operations
        System.out.println("\nCircular Linked List:");
        CircularLinkedList circularLinkedList = new CircularLinkedList();
        circularLinkedList.insert(10);
        circularLinkedList.insert(20);
        circularLinkedList.insert(30);
        circularLinkedList.traverse();
        circularLinkedList.delete(20);
        circularLinkedList.traverse();
    }
}
