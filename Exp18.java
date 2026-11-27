 
public class Exp18 {
    static final String V = "ABCDEF";
    static final int N = 6;
 
    static boolean[][] newGraph() { return new boolean[N][N]; }
    static void edge(boolean[][] g, char a, char b) { g[V.indexOf(a)][V.indexOf(b)] = g[V.indexOf(b)][V.indexOf(a)] = true; }
 
    // Reduction 1: Clique(G,k) -> IndependentSet(complement(G),k)   O(V^2)
    static boolean[][] complement(boolean[][] g) {
        boolean[][] c = newGraph();
        for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) c[i][j] = (i != j) && !g[i][j];
        return c;
    }
    // Reduction 2: IndependentSet(G,k) -> VertexCover(G,n-k)        O(1) on k
    static int coverSize(int k) { return N - k; }
 
    static String set(int mask) {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < N; i++) if ((mask >> i & 1) == 1) sb.append(sb.length() > 1 ? "," : "").append(V.charAt(i));
        return sb.append("}").toString();
    }
 
    static int findClique(boolean[][] g, int k) {
        for (int m = 0; m < (1 << N); m++) {
            if (Integer.bitCount(m) != k) continue;
            boolean ok = true;
            for (int i = 0; i < N && ok; i++) for (int j = i + 1; j < N && ok; j++)
                if ((m >> i & 1) == 1 && (m >> j & 1) == 1 && !g[i][j]) ok = false;
            if (ok) return m;
        }
        return -1;
    }
    static int findIndependentSet(boolean[][] g, int k) {
        for (int m = 0; m < (1 << N); m++) {
            if (Integer.bitCount(m) != k) continue;
            boolean ok = true;
            for (int i = 0; i < N && ok; i++) for (int j = i + 1; j < N && ok; j++)
                if ((m >> i & 1) == 1 && (m >> j & 1) == 1 && g[i][j]) ok = false;
            if (ok) return m;
        }
        return -1;
    }
    static int findVertexCover(boolean[][] g, int k) {
        for (int m = 0; m < (1 << N); m++) {
            if (Integer.bitCount(m) != k) continue;
            boolean ok = true;
            for (int i = 0; i < N && ok; i++) for (int j = i + 1; j < N && ok; j++)
                if (g[i][j] && (m >> i & 1) == 0 && (m >> j & 1) == 0) ok = false;
            if (ok) return m;
        }
        return -1;
    }
    static String res(int m) { return m < 0 ? "NO" : "YES " + set(m); }
 
    public static void main(String[] args) {
        boolean[][] g = newGraph();
        for (String e : new String[]{"AB","AC","BC","BD","CE","DE","DF","EF"}) edge(g, e.charAt(0), e.charAt(1));
        boolean[][] gc = complement(g);
 
        System.out.println("Edges of G           : AB AC BC BD CE DE DF EF");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) for (int j = i + 1; j < N; j++) if (gc[i][j]) sb.append(V.charAt(i)).append(V.charAt(j)).append(' ');
        System.out.println("Edges of complement  : " + sb.toString().trim());
 
        boolean allAgree = true;
        for (int k = 2; k <= 4; k++) {
            System.out.println("\n===== k = " + k + " =====");
            int c = findClique(g, k);
            System.out.println("Clique(G, " + k + ")                         : " + res(c));
            int is = findIndependentSet(gc, k);
            System.out.println("IndependentSet(complement(G), " + k + ")     : " + res(is) + "   [Clique -> IS]");
            int vc = findVertexCover(gc, coverSize(k));
            System.out.println("VertexCover(complement(G), " + coverSize(k) + ")        : " + res(vc) + "   [IS -> VC, k' = n - k]");
            boolean agree = (c >= 0) == (is >= 0) && (is >= 0) == (vc >= 0);
            allAgree &= agree;
            System.out.println("All three answers agree: " + agree);
 
            int is2 = findIndependentSet(g, k);
            int vc2 = findVertexCover(g, coverSize(k));
            System.out.println("IndependentSet(G, " + k + ")                 : " + res(is2));
            System.out.println("VertexCover(G, " + coverSize(k) + ")                      : " + res(vc2) + "   [IS -> VC]");
            System.out.println("Answers agree: " + ((is2 >= 0) == (vc2 >= 0)));
            allAgree &= (is2 >= 0) == (vc2 >= 0);
        }
        System.out.println("\nReductions verified on every tested instance: " + allAgree);
        System.out.println("Running time: complement = O(V^2), k -> n-k = O(1): both polynomial.");
    }
}
