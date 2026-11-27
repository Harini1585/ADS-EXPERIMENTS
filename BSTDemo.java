import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

class BinarySearchTree {
    Node root;

    // Insert a new node
    Node insert(Node root, int value) {
        if (root == null)
            return new Node(value);
        if (value < root.data)
            root.left = insert(root.left, value);
        else if (value > root.data)
            root.right = insert(root.right, value);
        return root;
    }

    // Search for a key
    boolean search(Node root, int key) {
        if (root == null)
            return false;
        if (root.data == key)
            return true;
        if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    // Find the minimum value node
    Node findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

    // Delete a node
    Node delete(Node root, int key) {
        if (root == null)
            return null;

        if (key < root.data) {
            root.left = delete(root.left, key);
        }
        else if (key > root.data) {
            root.right = delete(root.right, key);
        }
        else {
            // Case 1: Leaf node
            if (root.left == null && root.right == null)
                return null;

            // Case 2: Node with one child
            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;

            // Case 3: Node with two children
            Node successor = findMin(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }
        return root;
    }

    // Inorder traversal
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Preorder traversal
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Postorder traversal
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }
}

public class BSTDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();
        int choice, value;

        do {
            System.out.println("\n--- BINARY SEARCH TREE ---");
            System.out.println("1. Insert");
            System.out.println("2. Search");
            System.out.println("3. Delete");
            System.out.println("4. Inorder Traversal");
            System.out.println("5. Preorder Traversal");
            System.out.println("6. Postorder Traversal");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    value = sc.nextInt();
                    bst.root = bst.insert(bst.root, value);
                    System.out.println("Node inserted.");
                    break;
                case 2:
                    System.out.print("Enter value to search: ");
                    value = sc.nextInt();
                    if (bst.search(bst.root, value))
                        System.out.println("Element found.");
                    else
                        System.out.println("Element not found.");
                    break;
                case 3:
                    System.out.print("Enter value to delete: ");
                    value = sc.nextInt();
                    if (bst.search(bst.root, value)) {
                        bst.root = bst.delete(bst.root, value);
                        System.out.println("Node deleted.");
                    } else {
                        System.out.println("Element not found.");
                    }
                    break;
                case 4:
                    System.out.print("Inorder Traversal: ");
                    bst.inorder(bst.root);
                    System.out.println();
                    break;
                case 5:
                    System.out.print("Preorder Traversal: ");
                    bst.preorder(bst.root);
                    System.out.println();
                    break;
                case 6:
                    System.out.print("Postorder Traversal: ");
                    bst.postorder(bst.root);
                    System.out.println();
                    break;
                case 7:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}