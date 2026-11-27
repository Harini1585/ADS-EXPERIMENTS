import java.util.Arrays;

class RBNode {
    int data;
    boolean isRed;                  // true = RED, false = BLACK
    RBNode left, right, parent;
    int col;                        // horizontal position used when drawing

    RBNode(int value, RBNode nil) {
        data = value;
        isRed = true;               // every new node is RED
        left = right = parent = nil;
    }
}

class RedBlackTree {
    RBNode root;
    RBNode nil;                     // sentinel leaf, always BLACK

    // Box-drawing characters (written as escapes so any source encoding works)
    static final char V    = '\u2502';   // │
    static final char H    = '\u2500';   // ─
    static final char TL   = '\u250C';   // ┌
    static final char TR   = '\u2510';   // ┐
    static final char BL   = '\u2514';   // └
    static final char BR   = '\u2518';   // ┘
    static final char TEE  = '\u2534';   // ┴

    static final int COL_WIDTH   = 7;    // horizontal space per node
    static final int LEFT_MARGIN = 2;

    RedBlackTree() {
        nil = new RBNode(0, null);
        nil.isRed = false;
        nil.left = nil.right = nil.parent = nil;
        root = nil;
    }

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
        System.out.println("    Left rotation at " + x.data);
    }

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
        System.out.println("    Right rotation at " + y.data);
    }

    void insert(int value) {
        System.out.println("\nInserting " + value);

        RBNode z = new RBNode(value, nil);
        RBNode y = nil;
        RBNode x = root;

        while (x != nil) {                     // standard BST descent
            if (value == x.data) {
                System.out.println("    Duplicate value, ignored");
                return;
            }
            y = x;
            x = (value < x.data) ? x.left : x.right;
        }

        z.parent = y;
        if (y == nil) root = z;
        else if (value < y.data) y.left = z;
        else y.right = z;

        System.out.println("    Node " + value + " colored RED");
        insertFixup(z);
    }

    void insertFixup(RBNode z) {
        while (z.parent.isRed) {
            RBNode p = z.parent;
            RBNode g = p.parent;

            if (p == g.left) {
                RBNode u = g.right;                        // uncle
                if (u.isRed) {
                    System.out.println("    Case 1 (uncle " + u.data + " is RED): recolor");
                    p.isRed = false;
                    u.isRed = false;
                    g.isRed = true;
                    z = g;
                } else {
                    if (z == p.right) {
                        System.out.println("    Case 2 (uncle " + u.data + " is BLACK, zig-zag): rotate");
                        z = p;
                        leftRotate(z);
                        p = z.parent;
                    }
                    System.out.println("    Case 3 (uncle " + u.data + " is BLACK, straight line): recolor and rotate");
                    p.isRed = false;
                    g.isRed = true;
                    rightRotate(g);
                }
            } else {
                RBNode u = g.left;                         // uncle (mirror case)
                if (u.isRed) {
                    System.out.println("    Case 1 (uncle " + u.data + " is RED): recolor");
                    p.isRed = false;
                    u.isRed = false;
                    g.isRed = true;
                    z = g;
                } else {
                    if (z == p.left) {
                        System.out.println("    Case 2 (uncle " + u.data + " is BLACK, zig-zag): rotate");
                        z = p;
                        rightRotate(z);
                        p = z.parent;
                    }
                    System.out.println("    Case 3 (uncle " + u.data + " is BLACK, straight line): recolor and rotate");
                    p.isRed = false;
                    g.isRed = true;
                    leftRotate(g);
                }
            }
        }

        if (root.isRed) {
            root.isRed = false;                            // root is always BLACK
            System.out.println("    Root colored BLACK");
        }
    }

    // ---------- Tree diagram ----------

    void display() {
        System.out.println("\nRed-Black Tree structure:");
        if (root == nil) {
            System.out.println("(empty tree)");
            return;
        }

        int[] next = {0};
        assignColumns(root, next);            // in-order position -> column
        int nodes = next[0];
        int levels = levels(root);
        int rows = 3 * levels - 2;            // node row, line row, branch row per level
        int width = LEFT_MARGIN + nodes * COL_WIDTH;

        char[][] canvas = new char[rows][width];
        for (char[] line : canvas) Arrays.fill(line, ' ');

        drawNode(root, 0, canvas);

        for (char[] line : canvas) {
            System.out.println(new String(line).replaceAll("\\s+$", ""));
        }
        System.out.println("(R = RED, B = BLACK)");
    }

    // Left-to-right order of nodes decides their horizontal position
    void assignColumns(RBNode n, int[] next) {
        if (n == nil) return;
        assignColumns(n.left, next);
        n.col = LEFT_MARGIN + next[0] * COL_WIDTH;
        next[0]++;
        assignColumns(n.right, next);
    }

    int levels(RBNode n) {
        if (n == nil) return 0;
        return 1 + Math.max(levels(n.left), levels(n.right));
    }

    void drawNode(RBNode n, int row, char[][] c) {
        if (n == nil) return;

        String label = n.data + (n.isRed ? "(R)" : "(B)");
        int x = n.col;
        putText(c, row, x - label.length() / 2, label);

        boolean hasLeft = n.left != nil;
        boolean hasRight = n.right != nil;

        if (hasLeft || hasRight) {
            c[row + 1][x] = V;                             // stem down from parent

            int from = hasLeft ? n.left.col : x;
            int to = hasRight ? n.right.col : x;
            for (int i = from; i <= to; i++) c[row + 2][i] = H;

            if (hasLeft) c[row + 2][n.left.col] = TL;      // branch to left child
            if (hasRight) c[row + 2][n.right.col] = TR;    // branch to right child

            if (hasLeft && hasRight) c[row + 2][x] = TEE;
            else if (hasLeft) c[row + 2][x] = BR;
            else c[row + 2][x] = BL;
        }

        drawNode(n.left, row + 3, c);
        drawNode(n.right, row + 3, c);
    }

    void putText(char[][] c, int row, int start, String text) {
        for (int i = 0; i < text.length(); i++) {
            int col = start + i;
            if (col >= 0 && col < c[row].length) c[row][col] = text.charAt(i);
        }
    }

    // ---------- Property check ----------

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
}

public class RBTConstruct {

    public static void main(String[] args) {
        int[] elements = {50, 30, 70, 20, 40, 60, 80, 35, 45};   // input list
        RedBlackTree rbt = new RedBlackTree();

        System.out.print("Input list: ");
        for (int i = 0; i < elements.length; i++) {
            System.out.print(elements[i] + (i < elements.length - 1 ? ", " : "\n"));
        }

        for (int value : elements) {
            rbt.insert(value);
        }

        rbt.display();
        System.out.println("\nValid Red-Black Tree: " + rbt.isValid());
    }
}