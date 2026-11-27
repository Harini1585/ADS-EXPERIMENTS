import java.util.*;
 
public class Exp15 {
    static final int INF = 1_000_000_000;
    static final String V = "ABCDE";
 
    static String fmt(int x) { return x >= INF / 2 ? "INF" : String.valueOf(x); }
 
    static void print(String title, int[][] d) {
        System.out.println(title);
        System.out.print("     ");
        for (char c : V.toCharArray()) System.out.printf("%5s", c);
        System.out.println();
        for (int i = 0; i < d.length; i++) {
            System.out.printf("%5s", V.charAt(i));
            for (int j = 0; j < d.length; j++) System.out.printf("%5s", fmt(d[i][j]));
            System.out.println();
        }
        System.out.println();
    }
 
    // returns true if a negative cycle exists
    static boolean floydWarshall(int[][] w, int[][] dist, int[][] next, boolean show) {
        int n = w.length;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                dist[i][j] = w[i][j];
                next[i][j] = (i != j && w[i][j] < INF) ? j : -1;
            }
        if (show) print("D(0): initial weight matrix", dist);
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (dist[i][k] < INF && dist[k][j] < INF && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
            if (show) print("D(" + (k + 1) + "): after allowing intermediate vertex " + V.charAt(k), dist);
        }
        for (int i = 0; i < n; i++) if (dist[i][i] < 0) return true;
        return false;
    }
 
    static String path(int[][] next, int[][] dist, int u, int v) {
        if (dist[u][v] >= INF / 2) return "no path";
        StringBuilder sb = new StringBuilder().append(V.charAt(u));
        while (u != v) { u = next[u][v]; sb.append(" -> ").append(V.charAt(u)); }
        return sb.toString();
    }
 
    static int[][] base() {
        int n = 5;
        int[][] w = new int[n][n];
        for (int[] r : w) Arrays.fill(r, INF);
        for (int i = 0; i < n; i++) w[i][i] = 0;
        w[0][1] = 3; w[0][2] = 8; w[0][4] = -4;
        w[1][3] = 1; w[1][4] = 7;
        w[2][1] = 4;
        w[3][0] = 2; w[3][2] = -5;
        w[4][3] = 6;
        return w;
    }
 
    public static void main(String[] args) {
        int n = 5;
        int[][] w = base(), dist = new int[n][n], next = new int[n][n];
        boolean neg = floydWarshall(w, dist, next, true);
        System.out.println("Negative cycle detected? " + neg + "\n");
 
        System.out.println("Cheapest routes (all pairs from A, and a few others):");
        for (int v = 1; v < n; v++)
            System.out.printf("  A to %c : cost %3s   route %s%n", V.charAt(v), fmt(dist[0][v]), path(next, dist, 0, v));
        int[][] pairs = {{3, 4}, {2, 4}, {4, 2}};
        for (int[] p : pairs)
            System.out.printf("  %c to %c : cost %3s   route %s%n", V.charAt(p[0]), V.charAt(p[1]),
                fmt(dist[p[0]][p[1]]), path(next, dist, p[0], p[1]));
 
        System.out.println("\n--- Test with extra edge E->B of weight -8 ---");
        int[][] w2 = base();
        w2[4][1] = -8;
        int[][] d2 = new int[n][n], n2 = new int[n][n];
        boolean neg2 = floydWarshall(w2, d2, n2, false);
        System.out.println("Negative cycle detected? " + neg2);
        for (int i = 0; i < n; i++)
            if (d2[i][i] < 0) System.out.println("  dist[" + V.charAt(i) + "][" + V.charAt(i) + "] = " + d2[i][i] + " (< 0)");
    }
}
