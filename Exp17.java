import java.util.*;
 
public class Exp17 {
    // literal: +i means xi, -i means NOT xi (variables numbered from 1)
    static boolean verify(int[][] formula, boolean[] a) {
        for (int[] clause : formula) {
            boolean sat = false;
            for (int lit : clause) {
                boolean val = a[Math.abs(lit)];
                if ((lit > 0) == val) { sat = true; break; }
            }
            if (!sat) return false;
        }
        return true;
    }
 
    static boolean[] fromMask(int n, long mask) {
        boolean[] a = new boolean[n + 1];
        for (int i = 1; i <= n; i++) a[i] = ((mask >> (i - 1)) & 1) == 1;
        return a;
    }
 
    static String show(boolean[] a) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < a.length; i++) sb.append("x").append(i).append("=").append(a[i] ? 1 : 0).append(i < a.length - 1 ? " " : "");
        return sb.toString();
    }
 
    static long count;
    static List<boolean[]> solveAll(int[][] f, int n) {
        List<boolean[]> sols = new ArrayList<>();
        count = 0;
        for (long m = 0; m < (1L << n); m++) {
            count++;
            boolean[] a = fromMask(n, m);
            if (verify(f, a)) sols.add(a);
        }
        return sols;
    }
 
    public static void main(String[] args) {
        int[][] f = {{1,-2,3},{-1,2,4},{-3,-4,2},{1,3,-4},{-1,-2,-3}};
        System.out.println("Formula: (x1 v ~x2 v x3) ^ (~x1 v x2 v x4) ^ (~x3 v ~x4 v x2) ^ (x1 v x3 v ~x4) ^ (~x1 v ~x2 v ~x3)\n");
 
        boolean[] good = {false, true, true, false, true};   // x1=1 x2=1 x3=0 x4=1
        boolean[] bad  = {false, true, true, true, true};    // all true
        System.out.println("Verify [" + show(good) + "] -> " + (verify(f, good) ? "SATISFIES" : "does NOT satisfy"));
        System.out.println("Verify [" + show(bad)  + "] -> " + (verify(f, bad)  ? "SATISFIES" : "does NOT satisfy"));
 
        List<boolean[]> sols = solveAll(f, 4);
        System.out.println("\nBrute force over n = 4 variables: " + count + " assignments tested, " + sols.size() + " satisfying:");
        for (boolean[] s : sols) System.out.println("  " + show(s));
 
        System.out.println("\nTiming on random 3-SAT formulas (m = 4n clauses, seed 42):");
        System.out.printf("%-4s %-8s %-18s %-18s %-22s%n", "n", "clauses", "verify (ns)", "solve all (ms)", "assignments tested");
        Random rnd = new Random(42);
        for (int n : new int[]{4, 8, 12, 16, 20}) {
            int m = 4 * n;
            int[][] g = new int[m][3];
            for (int[] c : g) {
                for (int j = 0; j < 3; j++) {
                    int v = 1 + rnd.nextInt(n);
                    c[j] = rnd.nextBoolean() ? v : -v;
                }
            }
            boolean[] a = fromMask(n, rnd.nextLong() & ((1L << n) - 1));
            for (int w = 0; w < 20000; w++) verify(g, a);          // warm-up
            long t0 = System.nanoTime();
            for (int r = 0; r < 1000; r++) verify(g, a);
            long verNs = (System.nanoTime() - t0) / 1000;
            t0 = System.nanoTime();
            List<boolean[]> s = solveAll(g, n);
            double ms = (System.nanoTime() - t0) / 1e6;
            System.out.printf("%-4d %-8d %-18d %-18.2f %-22d%n", n, m, verNs, ms, count);
        }
    }
}
