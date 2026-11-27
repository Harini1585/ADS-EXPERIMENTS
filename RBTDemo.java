import java.util.Scanner;

class RBNode {
    int data;
    boolean isRed;              // true = RED, false = BLACK
    RBNode left, right, parent;

    RBNode(int value, RBNode nil) {
        data = value;
        isRed = true;           // new nodes are always inserted as RED
        left = right = parent = nil;
    }
}

class RedBlackTree {
    RBNode root;
    RBNode nil;                 // sentinel leaf, always BLACK

    RedBlackTree() {
        nil = new RBNode(0, null);
        nil.isRed = false;
        nil.left = nil.right = nil.parent = nil;
        root = nil;
    }

    // ---------- Rotations ----------

    // Left rotation around x
    void leftRotate(RBNode x) {
        RBNode y = x.right;
        x.right = y.left;
        if (y.left != nil) y.left.parent = x;
        y.parent = x.parent;
        if (x.parent == nil) root = y;
        else if (x == x.parent.left) x.parent.left = y;
        else x.parent.right = y;
        y.left = x;
        x.parent = y;
        System.out.println("   [Left rotation at " + x.data + "]");
    }

    // Right rotation around y
    void rightRotate(RBNode y) {
        RBNode x = y.left;
        y.left = x.right;
        if (x.right != nil) x.right.parent = y;
        x.parent = y.parent;
        if (y.parent == nil) root = x;
        else if (y == y.parent.right) y.parent.right = x;
        else y.parent.left = x;
        x.right = y;
        y.parent = x;
        System.out.println("   [Right rotation at " + y.data + "]");
    }

    // ---------- Search ----------

    RBNode search(int key) {
        RBNode x = root;
        while (x != nil && key != x.data) {
            x = (key < x.data) ? x.left : x.right;
        }
        return x;
    }

    boolean contains(int key) {
        return search(key) != nil;
    }

    // ---------- Insertion ----------

    boolean insert(int value) {
        if (contains(value)) return false;

        RBNode z = new RBNode(value, nil);
        RBNode y = nil;
        RBNode x = root;

        while (x != nil) {                  // standard BST descent
            y = x;
            x = (value < x.data) ? x.left : x.right;
        }

        z.parent = y;
        if (y == nil) root = z;
        else if (value < y.data) y.left = z;
        else y.right = z;

        insertFixup(z);
        return true;
    }

    void insertFixup(RBNode z) {
        while (z.parent.isRed) {
            if (z.parent == z.parent.parent.left) {
                RBNode uncle = z.parent.parent.right;
                if (uncle.isRed) {
                    // Case 1: uncle is RED -> recolor and move up
                    System.out.println("   [Recolor: parent, uncle -> BLACK; grandparent -> RED]");
                    z.parent.isRed = false;
                    uncle.isRed = false;
                    z.parent.parent.isRed = true;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.right) {
                        // Case 2: uncle BLACK, z is right child -> rotate to Case 3
                        z = z.parent;
                        leftRotate(z);
                    }
                    // Case 3: uncle BLACK, z is left child -> recolor and rotate
                    z.parent.isRed = false;
                    z.parent.parent.isRed = true;
                    rightRotate(z.parent.parent);
                }
            } else {
                // Mirror case: parent is a right child
                RBNode uncle = z.parent.parent.left;
                if (uncle.isRed) {
                    System.out.println("   [Recolor: parent, uncle -> BLACK; grandparent -> RED]");
                    z.parent.isRed = false;
                    uncle.isRed = false;
                    z.parent.parent.isRed = true;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.left) {
                        z = z.parent;
                        rightRotate(z);
                    }
                    z.parent.isRed = false;
                    z.parent.parent.isRed = true;
                    leftRotate(z.parent.parent);
                }
            }
        }
        root.isRed = false;         // root is always BLACK
    }

    // ---------- Deletion ----------

    void transplant(RBNode u, RBNode v) {
        if (u.parent == nil) root = v;
        else if (u == u.parent.left) u.parent.left = v;
        else u.parent.right = v;
        v.parent = u.parent;        // set even when v is nil
    }

    RBNode minimum(RBNode x) {
        while (x.left != nil) x = x.left;
        return x;
    }

    boolean delete(int key) {
        RBNode z = search(key);
        if (z == nil) return false;

        RBNode y = z;
        boolean yOriginalRed = y.isRed;
        RBNode x;

        if (z.left == nil) {
            x = z.right;
            transplant(z, z.right);
        } else if (z.right == nil) {
            x = z.left;
            transplant(z, z.left);
        } else {
            y = minimum(z.right);   // in-order successor
            yOriginalRed = y.isRed;
            x = y.right;
            if (y.parent == z) {
                x.parent = y;
            } else {
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }
            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
            y.isRed = z.isRed;
        }

        // Removing a BLACK node can break the black-height property
        if (!yOriginalRed) deleteFixup(x);
        return true;
    }

    void deleteFixup(RBNode x) {
        while (x != root && !x.isRed) {
            if (x == x.parent.left) {
                RBNode w = x.parent.right;          // sibling
                if (w.isRed) {
                    // Case 1: RED sibling -> make sibling BLACK and rotate
                    w.isRed = false;
                    x.parent.isRed = true;
                    leftRotate(x.parent);
                    w = x.parent.right;
                }
                if (!w.left.isRed && !w.right.isRed) {
                    // Case 2: BLACK sibling with BLACK children -> recolor
                    w.isRed = true;
                    x = x.parent;
                } else {
                    if (!w.right.isRed) {
                        // Case 3: sibling's far child is BLACK -> rotate sibling
                        w.left.isRed = false;
                        w.isRed = true;
                        rightRotate(w);
                        w = x.parent.right;
                    }
                    // Case 4: sibling's far child is RED -> final rotation
                    w.isRed = x.parent.isRed;
                    x.parent.isRed = false;
                    w.right.isRed = false;
                    leftRotate(x.parent);
                    x = root;
                }
            } else {
                // Mirror case
                RBNode w = x.parent.left;
                if (w.isRed) {
                    w.isRed = false;
                    x.parent.isRed = true;
                    rightRotate(x.parent);
                    w = x.parent.left;
                }
                if (!w.right.isRed && !w.left.isRed) {
                    w.isRed = true;
                    x = x.parent;
                } else {
                    if (!w.left.isRed) {
                        w.right.isRed = false;
                        w.isRed = true;
                        leftRotate(w);
                        w = x.parent.left;
                    }
                    w.isRed = x.parent.isRed;
                    x.parent.isRed = false;
                    w.left.isRed = false;
                    rightRotate(x.parent);
                    x = root;
                }
            }
        }
        x.isRed = false;
    }

    // ---------- Traversals (show color of each node) ----------

    String label(RBNode n) {
        return n.data + (n.isRed ? "(R)" : "(B)");
    }

    void inorder(RBNode n) {
        if (n != nil) {
            inorder(n.left);
            System.out.print(label(n) + " ");
            inorder(n.right);
        }
    }

    void preorder(RBNode n) {
        if (n != nil) {
            System.out.print(label(n) + " ");
            preorder(n.left);
            preorder(n.right);
        }
    }

    void postorder(RBNode n) {
        if (n != nil) {
            postorder(n.left);
            postorder(n.right);
            System.out.print(label(n) + " ");
        }
    }

    // ---------- Display ----------

    void printTree(RBNode n, String indent, boolean isLeft) {
        if (n == nil) return;
        printTree(n.right, indent + (isLeft ? "|   " : "    "), false);
        System.out.println(indent + (isLeft ? "\\-- " : "/-- ") + label(n));
        printTree(n.left, indent + (isLeft ? "    " : "|   "), true);
    }

    // ---------- Property checks ----------

    // Returns black height, or -1 if a Red-Black property is violated
    int blackHeight(RBNode n) {
        if (n == nil) return 1;
        if (n.isRed && (n.left.isRed || n.right.isRed)) return -1;
        int l = blackHeight(n.left);
        int r = blackHeight(n.right);
        if (l == -1 || r == -1 || l != r) return -1;
        return l + (n.isRed ? 0 : 1);
    }

    boolean isValid() {
        if (root == nil) return true;
        if (root.isRed) return false;
        return blackHeight(root) != -1;
    }

    int height(RBNode n) {
        if (n == nil) return 0;
        return 1 + Math.max(height(n.left), height(n.right));
    }
}

public class RBTDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RedBlackTree rbt = new RedBlackTree();
        int choice, value;

        do {
            System.out.println("\n--- RED-BLACK TREE ---");
            System.out.println("1. Insert");
            System.out.println("2. Search");
            System.out.println("3. Delete");
            System.out.println("4. Inorder Traversal");
            System.out.println("5. Preorder Traversal");
            System.out.println("6. Postorder Traversal");
            System.out.println("7. Display Tree");
            System.out.println("8. Check Properties");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    value = sc.nextInt();
                    if (rbt.insert(value))
                        System.out.println("Node inserted.");
                    else
                        System.out.println("Duplicate value, not inserted.");
                    break;
                case 2:
                    System.out.print("Enter value to search: ");
                    value = sc.nextInt();
                    if (rbt.contains(value))
                        System.out.println("Element found.");
                    else
                        System.out.println("Element not found.");
                    break;
                case 3:
                    System.out.print("Enter value to delete: ");
                    value = sc.nextInt();
                    if (rbt.delete(value))
                        System.out.println("Node deleted.");
                    else
                        System.out.println("Element not found.");
                    break;
                case 4:
                    System.out.print("Inorder Traversal: ");
                    rbt.inorder(rbt.root);
                    System.out.println();
                    break;
                case 5:
                    System.out.print("Preorder Traversal: ");
                    rbt.preorder(rbt.root);
                    System.out.println();
                    break;
                case 6:
                    System.out.print("Postorder Traversal: ");
                    rbt.postorder(rbt.root);
                    System.out.println();
                    break;
                case 7:
                    if (rbt.root == rbt.nil)
                        System.out.println("Tree is empty.");
                    else
                        rbt.printTree(rbt.root, "", true);
                    System.out.println("(R = Red, B = Black)");
                    break;
                case 8:
                    System.out.println("Height: " + rbt.height(rbt.root));
                    System.out.println("Valid Red-Black Tree: " + rbt.isValid());
                    break;
                case 9:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 9);

        sc.close();
    }
}