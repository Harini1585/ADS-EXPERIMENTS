class BSTNode {
    int data;
    BSTNode left, right;

    BSTNode(int value) {
        data = value;
        left = right = null;
    }
}

public class BSTTraversal {

    // Insert a value while maintaining the BST property
    static BSTNode insert(BSTNode root, int value) {
        if (root == null)
            return new BSTNode(value);
        if (value < root.data)
            root.left = insert(root.left, value);
        else if (value > root.data)
            root.right = insert(root.right, value);
        return root;   // duplicates are ignored
    }

    // Display the tree sideways: right subtree on top, root on the left
    static void display(BSTNode root, String indent) {
        if (root == null)
            return;
        display(root.right, indent + "        ");
        System.out.println(indent + root.data);
        display(root.left, indent + "        ");
    }

    // Inorder: Left, Root, Right
    static void inorder(BSTNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Preorder: Root, Left, Right
    static void preorder(BSTNode root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Postorder: Left, Right, Root
    static void postorder(BSTNode root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static void main(String[] args) {
        int[] elements = {50, 30, 70, 20, 40, 60, 80, 35, 45};
        BSTNode root = null;

        // Step 1: Build the BST in the given order
        System.out.print("Input list: ");
        for (int i = 0; i < elements.length; i++) {
            System.out.print(elements[i] + (i < elements.length - 1 ? ", " : "\n"));
            root = insert(root, elements[i]);
        }

        // Step 2: Display the structure
        System.out.println("\nBST Structure (tilted, right subtree at top):");
        display(root, "");

        // Step 3: Traversals
        System.out.print("\nInorder Traversal:   ");
        inorder(root);
        System.out.println();

        System.out.print("Preorder Traversal:  ");
        preorder(root);
        System.out.println();

        System.out.print("Postorder Traversal: ");
        postorder(root);
        System.out.println();
    }
}