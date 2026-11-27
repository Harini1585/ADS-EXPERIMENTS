
import java.util.*;

public class BellmanFord2 {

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

        int dist[] = new int[V + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[source] = 0;

        System.out.println("Bellman-Ford Algorithm");
        System.out.println("Source Vertex: 1\n");

        // Relax all edges V-1 times
        for (int i = 1; i < V; i++) {

            for (Edge e : edges) {

                if (dist[e.src] != Integer.MAX_VALUE &&
                    dist[e.src] + e.weight < dist[e.dest]) {

                    dist[e.dest] =
                        dist[e.src] + e.weight;
                }
            }

            System.out.println("Iteration " + i + ": "
                    + Arrays.toString(
                        Arrays.copyOfRange(dist, 1, V + 1)));
        }

        // Check negative weight cycle
        for (Edge e : edges) {

            if (dist[e.src] != Integer.MAX_VALUE &&
                dist[e.src] + e.weight < dist[e.dest]) {

                System.out.println(
                    "\nNegative Weight Cycle Detected!");

                return;
            }
        }

        System.out.println("\nNo Negative Weight Cycle Detected.");
    }

    public static void main(String args[]) {

        int V = 4;

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(1, 3, 5));
        edges.add(new Edge(1, 2, 4));
        edges.add(new Edge(3, 2, 7));
        edges.add(new Edge(2, 4, 7));
        edges.add(new Edge(4, 3, -15));

        bellmanFord(V, edges, 1);
    }
}
