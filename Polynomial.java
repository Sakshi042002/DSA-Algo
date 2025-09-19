package ass1;

public class Polynomial {
//    3rd Question
    // Node to represent each term of the polynomial
    static class Node {
        int coefficient;
        int exponent;
        Node next;

        // Constructor to create a new term
        Node(int coefficient, int exponent) {
            this.coefficient = coefficient;
            this.exponent = exponent;
            this.next = null;
        }
    }

    private Node head;

    public Polynomial() {
        head = null;
    }

    // Add a new term to the polynomial
    public void addTerm(int coefficient, int exponent) {
        Node newNode = new Node(coefficient, exponent);
        if (head == null || head.exponent < exponent) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null && current.next.exponent > exponent) {
                current = current.next;
            }
            if (current.next != null && current.next.exponent == exponent) {
                current.next.coefficient += coefficient;
            } else {
                newNode.next = current.next;
                current.next = newNode;
            }
        }
    }

    // Print the polynomial
    public void printPolynomial() {
        Node temp = head;
        while (temp != null) {
            if (temp.coefficient > 0 && temp != head) {
                System.out.print("+");
            }
            System.out.print(temp.coefficient + "x^" + temp.exponent + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Add two polynomials
    public static Polynomial addPolynomials(Polynomial p1, Polynomial p2) {
        Polynomial result = new Polynomial();
        Node temp1 = p1.head;
        Node temp2 = p2.head;

        while (temp1 != null && temp2 != null) {
            if (temp1.exponent == temp2.exponent) {
                int sum = temp1.coefficient + temp2.coefficient;
                if (sum != 0) {
                    result.addTerm(sum, temp1.exponent);
                }
                temp1 = temp1.next;
                temp2 = temp2.next;
            } else if (temp1.exponent > temp2.exponent) {
                result.addTerm(temp1.coefficient, temp1.exponent);
                temp1 = temp1.next;
            } else {
                result.addTerm(temp2.coefficient, temp2.exponent);
                temp2 = temp2.next;
            }
        }

        // Add remaining terms from p1
        while (temp1 != null) {
            result.addTerm(temp1.coefficient, temp1.exponent);
            temp1 = temp1.next;
        }

        // Add remaining terms from p2
        while (temp2 != null) {
            result.addTerm(temp2.coefficient, temp2.exponent);
            temp2 = temp2.next;
        }

        return result;
    }

    public static void main(String[] args) {
        Polynomial p1 = new Polynomial();
        p1.addTerm(5, 3); // 5x^3
        p1.addTerm(4, 2); // 4x^2
        p1.addTerm(2, 1); // 2x^1

        Polynomial p2 = new Polynomial();
        p2.addTerm(3, 3); // 3x^3
        p2.addTerm(2, 2); // 2x^2
        p2.addTerm(1, 0); // 1x^0

        System.out.print("Polynomial 1: ");
        p1.printPolynomial();
        System.out.print("Polynomial 2: ");
        p2.printPolynomial();

        Polynomial result = addPolynomials(p1, p2);

        System.out.print("Result of Addition: ");
        result.printPolynomial();
    }
}

