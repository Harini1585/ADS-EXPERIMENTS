 
public class Exp16 {
    static final String V = "ABCDEF";
    static boolean[][] adj = new boolean[6][6];
    static int ops;   // basic-operation counter
 
    static void edge(char a, char b) { adj[V.indexOf(a)][V.indexOf(b)] = adj[V.indexOf(b)][V.indexOf(a)] = true; }
 
    static String verify(String[] cert) {
        ops = 0;
        int n = V.length();
        ops++; if (cert.length != n + 1) return "REJECTED: length " + cert.length + " but expected " + (n + 1);
        ops++; if (!cert[0].equals(cert[n])) return "REJECTED: first and last vertex differ";
        boolean[] seen = new boolean[n];
        for (int i = 0; i < n; i++) {
            int v = V.indexOf(cert[i]);
            ops++; if (v < 0) return "REJECTED: unknown vertex " + cert[i];
            ops++; if (seen[v]) return "REJECTED: vertex " + cert[i] + " repeated";
            seen[v] = true;
        }
        for (int i = 0; i < n; i++) {
            ops++;
            if (!adj[V.indexOf(cert[i])][V.indexOf(cert[i + 1])])
                return "REJECTED: no road between " + cert[i] + " and " + cert[i + 1];
        }
        return "ACCEPTED: valid Hamiltonian cycle";
    }
 
    public static void main(String[] args) {
        String[] roads = {"AB","BC","CD","DE","EF","FA","AD","BE"};
        for (String r : roads) edge(r.charAt(0), r.charAt(1));
 
        System.out.println("Adjacency matrix:");
        System.out.print("   ");
        for (char c : V.toCharArray()) System.out.print(c + " ");
        System.out.println();
        for (int i = 0; i < 6; i++) {
            System.out.print(V.charAt(i) + "  ");
            for (int j = 0; j < 6; j++) System.out.print((adj[i][j] ? 1 : 0) + " ");
            System.out.println();
        }
 
        String[][] tests = {
            {"A","B","C","D","E","F","A"},
            {"A","B","C","B","E","F","A"},
            {"A","C","B","D","E","F","A"},
            {"A","B","C","D","A"},
            {"A","B","C","D","E","F","B"}
        };
        String[] labels = {"valid tour", "repeated depot", "non-existent road", "too short", "does not return to start"};
        System.out.println("\nVerification results:");
        for (int i = 0; i < tests.length; i++) {
            String res = verify(tests[i]);
            System.out.printf("%d) %-26s %-22s -> %s  [operations = %d]%n", i + 1, labels[i],
                String.join("-", tests[i]), res, ops);
        }
 
        int n = 6; long f = 1;
        for (int i = 2; i <= n - 1; i++) f *= i;
        System.out.println("\nVerifier cost  : at most about 3n = " + 3 * n + " basic checks, i.e. O(V) with an adjacency matrix");
        System.out.println("Brute force    : up to (V-1)!/2 = " + f / 2 + " distinct tours for V = " + n);
        for (int v : new int[]{10, 15, 20}) {
            double g = 1; for (int i = 2; i <= v - 1; i++) g *= i;
            System.out.printf("  V = %2d : verifier ~%d steps, brute force ~%.3e tours%n", v, 3 * v, g / 2);
        }
    }
}
