import java.util.*;

public class NetworkTraversal {
    static Map<String, List<String>> g = new LinkedHashMap<>();
    static Map<String, Integer> disc = new LinkedHashMap<>(), fin = new HashMap<>();
    static Map<String, String> dpar = new HashMap<>();
    static List<String> dfsOrder = new ArrayList<>();
    static List<String> edgeLog = new ArrayList<>();
    static int time = 0;
    static String cycle = null;

    static void addEdge(String a, String b) {
        g.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        g.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }

    static void bfs(String s, String dest) {
        Map<String, Integer> dist = new LinkedHashMap<>();
        Map<String, String> par = new HashMap<>();
        Queue<String> q = new LinkedList<>();
        dist.put(s, 0); par.put(s, null); q.add(s);
        while (!q.isEmpty()) {
            String u = q.poll();
            for (String v : g.get(u))
                if (!dist.containsKey(v)) {
                    dist.put(v, dist.get(u) + 1); par.put(v, u); q.add(v);
                }
        }
        System.out.println("BFS from " + s);
        System.out.printf("%-8s%-6s%s%n", "Router", "Dist", "Parent");
        for (String v : dist.keySet())
            System.out.printf("%-8s%-6d%s%n", v, dist.get(v), par.get(v));
        System.out.println("BFS order : " + String.join(" -> ", dist.keySet()));
        if (dist.containsKey(dest)) {
            LinkedList<String> p = new LinkedList<>();
            for (String x = dest; x != null; x = par.get(x)) p.addFirst(x);
            System.out.println("Min-hop path to " + dest + ": " + String.join(" -> ", p)
                    + " (" + dist.get(dest) + " hops)");
        } else System.out.println(dest + " is unreachable.");
        Set<String> un = new TreeSet<>(g.keySet());
        un.removeAll(dist.keySet());
        System.out.println("Unreachable routers: " + un);
    }

    static void dfs(String u, String parent) {
        disc.put(u, ++time); dfsOrder.add(u); dpar.put(u, parent);
        for (String v : g.get(u)) {
            if (!disc.containsKey(v)) {
                edgeLog.add("  " + u + "-" + v + ": Tree");
                dfs(v, u);
            } else if (!fin.containsKey(v) && !v.equals(parent)) {
                edgeLog.add("  " + u + "-" + v + ": Back");
                if (cycle == null) {
                    LinkedList<String> p = new LinkedList<>();
                    for (String x = u; ; x = dpar.get(x)) { p.addFirst(x); if (x.equals(v)) break; }
                    p.add(v);
                    cycle = String.join(" -> ", p);
                }
            }
        }
        fin.put(u, ++time);
    }

    public static void main(String[] args) {
        String[][] links = {{"R1","R2"},{"R1","R3"},{"R2","R4"},{"R2","R5"},
                {"R3","R5"},{"R5","R6"},{"R7","R8"}};
        for (String[] l : links) addEdge(l[0], l[1]);
        String src = "R1", dest = "R6";

        bfs(src, dest);

        dfs(src, null);
        System.out.println("\nDFS from " + src);
        System.out.printf("%-8s%-6s%s%n", "Router", "Disc", "Fin");
        for (String v : dfsOrder) System.out.printf("%-8s%-6d%d%n", v, disc.get(v), fin.get(v));
        System.out.println("DFS order : " + String.join(" -> ", dfsOrder));
        System.out.println("Edge classification:");
        edgeLog.forEach(System.out::println);
        System.out.println("Cycle found: " + (cycle != null));
        if (cycle != null) System.out.println("  e.g. cycle: " + cycle);
        System.out.println("\nTime complexity: O(V + E) for both BFS and DFS");
    }
}
