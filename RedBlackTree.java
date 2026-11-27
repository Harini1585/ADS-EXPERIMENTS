public class RedBlackTree {

    private static final boolean RED = true;
    private static final boolean BLACK = false;

    // true  -> red nodes are printed in red color
    // false -> red nodes are marked with an 'R' (use this if colors don't show)
    private static final boolean USE_COLOR = true;

    class Node {
        int data;
        boolean color;
        Node left, right, parent;

        Node(int data) {
            this.data = data;
            this.color = RED;
            this.left = NIL;
            this.right = NIL;
            this.parent = NIL;
        }
    }

    private final Node NIL = new Node(0);
    private Node root;

    public RedBlackTree() {
        NIL.color = BLACK;
        root = NIL;
    }

    private void leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        if (y.left != NIL) y.left.parent = x;
        y.parent = x.parent;
        if (x.parent == NIL) root = y;
        else if (x == x.parent.left) x.parent.left = y;
        else x.parent.right = y;
        y.left = x;
        x.parent = y;
    }

    private void rightRotate(Node y) {
        Node x = y.left;
        y.left = x.right;
        if (x.right != NIL) x.right.parent = y;
        x.parent = y.parent;
        if (y.parent == NIL) root = x;
        else if (y == y.parent.right) y.parent.right = x;
        else y.parent.left = x;
        x.right = y;
        y.parent = x;
    }

    public void insert(int data) {
        Node z = new Node(data);
        Node y = NIL;
        Node x = root;

        while (x != NIL) {
            y = x;
            if (z.data < x.data) x = x.left;
            else x = x.right;
        }

        z.parent = y;

        if (y == NIL) root = z;
        else if (z.data < y.data) y.left = z;
        else y.right = z;

        z.left = NIL;
        z.right = NIL;
        z.color = RED;

        fixInsertion(z);
    }

    private void fixInsertion(Node z) {
        while (z.parent.color == RED) {
            if (z.parent == z.parent.parent.left) {
                Node uncle = z.parent.parent.right;
                if (uncle.color == RED) {
                    z.parent.color = BLACK;
                    uncle.color = BLACK;
                    z.parent.parent.color = RED;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.right) {
                        z = z.parent;
                        leftRotate(z);
                    }
                    z.parent.color = BLACK;
                    z.parent.parent.color = RED;
                    rightRotate(z.parent.parent);
                }
            } else {
                Node uncle = z.parent.parent.left;
                if (uncle.color == RED) {
                    z.parent.color = BLACK;
                    uncle.color = BLACK;
                    z.parent.parent.color = RED;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.left) {
                        z = z.parent;
                        rightRotate(z);
                    }
                    z.parent.color = BLACK;
                    z.parent.parent.color = RED;
                    leftRotate(z.parent.parent);
                }
            }
        }
        root.color = BLACK;
    }

    // ---------- Tree drawing with diagonal branches ----------

    // A drawn (sub)tree: a character grid, a "red" mask, and the
    // column where this subtree's root label is centered.
    private static class Block {
        char[][] ch;
        boolean[][] red;
        int rootCol;
        int width, height;

        Block(int height, int width) {
            this.height = height;
            this.width = width;
            ch = new char[height][width];
            red = new boolean[height][width];
            for (char[] row : ch) java.util.Arrays.fill(row, ' ');
        }
    }

    private String label(Node n) {
        if (USE_COLOR)
            return "(" + n.data + ")";
        return "(" + n.data + (n.color == RED ? "R" : "") + ")";
    }

    private Block build(Node n) {
        String s = label(n);
        int len = s.length();

        if (n.left == NIL && n.right == NIL) {
            Block b = new Block(1, len);
            put(b, 0, 0, s, n.color == RED);
            b.rootCol = len / 2;
            return b;
        }

        Block L = (n.left  != NIL) ? build(n.left)  : null;
        Block R = (n.right != NIL) ? build(n.right) : null;

        int d;                 // vertical/horizontal distance parent -> child
        int leftOff = 0, rightOff = 0;
        int parentCol;

        if (L != null && R != null) {
            int gap = 2;
            int pl = L.rootCol;
            int pr = L.width + gap + R.rootCol;
            // need an even distance of at least 4 between child centers
            while ((pr - pl) % 2 != 0 || (pr - pl) < 4) {
                gap++;
                pr = L.width + gap + R.rootCol;
            }
            d = (pr - pl) / 2;
            leftOff = 0;
            rightOff = L.width + gap;
            parentCol = pl + d;
        } else if (L != null) {
            d = 2;
            parentCol = L.rootCol + d;
        } else {
            d = 2;
            parentCol = -d + R.rootCol;     // may be negative, fixed below
        }

        // shift everything so that no column is negative
        int shift = 0;
        if (R != null && L == null) {
            shift = Math.max(0, -parentCol);
            rightOff = shift;
            parentCol += shift;
        }
        int labelStart = parentCol - len / 2;
        if (labelStart < 0) {
            shift = -labelStart;
            leftOff += shift;
            rightOff += shift;
            parentCol += shift;
            labelStart = 0;
        }

        int childH = Math.max(L != null ? L.height : 0, R != null ? R.height : 0);
        int totalW = Math.max(labelStart + len,
                Math.max(L != null ? leftOff + L.width : 0,
                         R != null ? rightOff + R.width : 0));
        Block b = new Block(d + childH, totalW);
        b.rootCol = parentCol;

        put(b, 0, labelStart, s, n.color == RED);

        if (L != null) {
            copy(L, b, d, leftOff);
            for (int k = 1; k < d; k++)
                b.ch[k][parentCol - k] = '/';
        }
        if (R != null) {
            copy(R, b, d, rightOff);
            for (int k = 1; k < d; k++)
                b.ch[k][parentCol + k] = '\\';
        }
        return b;
    }

    private void put(Block b, int row, int col, String s, boolean isRed) {
        for (int i = 0; i < s.length(); i++) {
            b.ch[row][col + i] = s.charAt(i);
            b.red[row][col + i] = isRed;
        }
    }

    private void copy(Block src, Block dst, int rowOff, int colOff) {
        for (int r = 0; r < src.height; r++)
            for (int c = 0; c < src.width; c++)
                if (src.ch[r][c] != ' ') {
                    dst.ch[r + rowOff][c + colOff] = src.ch[r][c];
                    dst.red[r + rowOff][c + colOff] = src.red[r][c];
                }
    }

    public void display() {
        if (root == NIL) {
            System.out.println("Tree is empty.");
            return;
        }

        Block b = build(root);
        final String RED_ON = "\u001B[31;1m";
        final String RESET = "\u001B[0m";

        System.out.println("Red-Black Tree:\n");
        for (int r = 0; r < b.height; r++) {
            StringBuilder line = new StringBuilder();
            boolean inRed = false;
            for (int c = 0; c < b.width; c++) {
                boolean wantRed = USE_COLOR && b.red[r][c];
                if (wantRed && !inRed) line.append(RED_ON);
                if (!wantRed && inRed) line.append(RESET);
                inRed = wantRed;
                line.append(b.ch[r][c]);
            }
            if (inRed) line.append(RESET);
            // remove trailing spaces
            String out = line.toString().replaceAll("\\s+$", "");
            System.out.println(out);
        }
    }

    public static void main(String[] args) {
        RedBlackTree tree = new RedBlackTree();

        int[] elements = {30, 40, 50, 60, 20, 10, 70, 80, 90};

        for (int value : elements) {
            tree.insert(value);
        }

        tree.display();
    }
}
