
import java.util.*;

public class BellmanFord1 {

    static class Edge {
        int src, dest, weight;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    static void bellmanFord(int V, ArrayList<Edge> edges,
                            int source) {

        int dist[] = new int[V];
        int parent[] = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[source] = 0;

        System.out.println("Bellman-Ford Algorithm");
        System.out.println("Source Vertex: S\n");

        // Relax all edges V-1 times
        for (int i = 1; i < V; i++) {
            boolean updated = false;

            for (Edge e : edges) {
                if (dist[e.src] != Integer.MAX_VALUE &&
                    dist[e.src] + e.weight < dist[e.dest]) {

                    dist[e.dest] = dist[e.src] + e.weight;
                    parent[e.dest] = e.src;
                    updated = true;
                }
            }

            System.out.println("Iteration " + i + ": "
                    + Arrays.toString(dist));

            if (!updated)
                break;
        }

        // Check for negative weight cycle
        for (Edge e : edges) {
            if (dist[e.src] != Integer.MAX_VALUE &&
                dist[e.src] + e.weight < dist[e.dest]) {

                System.out.println(
                    "\nNegative weight cycle detected!");
                return;
            }
        }

        System.out.println("\nShortest Paths:");

        for (int i = 0; i < V; i++) {
            System.out.print((char)('S' + i) + " : ");

            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("Unreachable");
                continue;
            }

            System.out.print("Distance = " + dist[i]);
            System.out.print(", Path = ");

            ArrayList<Integer> path = new ArrayList<>();
            int current = i;

            while (current != -1) {
                path.add(current);
                current = parent[current];
            }

            Collections.reverse(path);

            for (int j = 0; j < path.size(); j++) {
                System.out.print(
                    (char)('S' + path.get(j))
                );

                if (j < path.size() - 1)
                    System.out.print(" -> ");
            }

            System.out.println();
        }

        System.out.println(
            "\nNo negative weight cycle detected.");
    }

    public static void main(String args[]) {

        int V = 5;

        ArrayList<Edge> edges = new ArrayList<>();

        // Edges from the given graph
        edges.add(new Edge(0, 1, 4));  // S -> A
        edges.add(new Edge(0, 2, 5));  // S -> B
        edges.add(new Edge(1, 2, -2)); // A -> B
        edges.add(new Edge(1, 3, 4));  // A -> C
        edges.add(new Edge(2, 3, 3));  // B -> C
        edges.add(new Edge(2, 4, 6));  // B -> D
        edges.add(new Edge(3, 4, 2));  // C -> D

        bellmanFord(V, edges, 0);
    }
}
