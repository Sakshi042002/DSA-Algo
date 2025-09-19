package ass1;

class Node {
    int data;
    Node left, right;

    public Node(int item) {
        data = item;
        left = right = null;
    }
}

class BinarySearchTree {
    Node root;

    // Insert a node into the BST
    void insert(int data) {
        root = insertRec(root, data);
    }

    Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    // Find the smallest node
    int findSmallest(Node node) {
        if (node.left == null) {
            return node.data;
        }
        return findSmallest(node.left);
    }

    // Find the largest node
    int findLargest(Node node) {
        if (node.right == null) {
            return node.data;
        }
        return findLargest(node.right);
    }

    // Count the number of nodes
    int countNodes(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    // Inorder traversal
    void inorderTraversal(Node node) {
        if (node != null) {
            inorderTraversal(node.left);
            System.out.print(node.data + " ");
            inorderTraversal(node.right);
        }
    }

    // Preorder traversal
    void preorderTraversal(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorderTraversal(node.left);
            preorderTraversal(node.right);
        }
    }

    // Postorder traversal
    void postorderTraversal(Node node) {
        if (node != null) {
            postorderTraversal(node.left);
            postorderTraversal(node.right);
            System.out.print(node.data + " ");
        }
    }

    // Driver method to test the BST
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        // Insert nodes into the BST
        bst.insert(50);
        bst.insert(30);
        bst.insert(20);
        bst.insert(40);
        bst.insert(70);
        bst.insert(60);
        bst.insert(80);

        // Perform operations
        System.out.println("Inorder Traversal:");
        bst.inorderTraversal(bst.root);

        System.out.println("\nPreorder Traversal:");
        bst.preorderTraversal(bst.root);

        System.out.println("\nPostorder Traversal:");
        bst.postorderTraversal(bst.root);

        System.out.println("\nSmallest Node: " + bst.findSmallest(bst.root));
        System.out.println("Largest Node: " + bst.findLargest(bst.root));
        System.out.println("Number of Nodes: " + bst.countNodes(bst.root));
    }
}
