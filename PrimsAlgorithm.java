public class PrimsAlgorithm {
 
    static final int V = 6;
 
    static void primMST(int graph[][]) {
        int parent[] = new int[V];
        int key[] = new int[V];
        boolean visited[] = new boolean[V];
 
        for (int i = 0; i < V; i++) {
            key[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }
 
        key[0] = 0;
        parent[0] = -1;
 
        int totalCost = 0;
 
        System.out.println("Prim's Algorithm");
        System.out.println("Starting Vertex: A\n");
 
        for (int count = 0; count < V; count++) {
            int min = Integer.MAX_VALUE;
            int u = -1;
 
            // Find minimum key among unvisited vertices
            for (int i = 0; i < V; i++) {
                if (!visited[i] && key[i] < min) {
                    min = key[i];
                    u = i;
                }
            }
 
            visited[u] = true;
 
            // Update adjacent vertices
            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 &&
                    !visited[v] &&
                    graph[u][v] < key[v]) {
 
                    key[v] = graph[u][v];
                    parent[v] = u;
                }
            }
        }
 
        System.out.println("Edges in Minimum Spanning Tree:");
 
        for (int i = 1; i < V; i++) {
            System.out.println(
                (char)('A' + parent[i]) + " - " +
                (char)('A' + i) + " : " +
                graph[i][parent[i]]
            );
 
            totalCost += graph[i][parent[i]];
        }
 
        System.out.println("\nTotal Minimum Cost: " + totalCost);
    }
 
    public static void main(String args[]) {
        int graph[][] = {
            {0, 4, 3, 0, 0, 0},
            {4, 0, 2, 5, 0, 0},
            {3, 2, 0, 6, 4, 0},
            {0, 5, 6, 0, 1, 2},
            {0, 0, 4, 1, 0, 3},
            {0, 0, 0, 2, 3, 0}
        };
 
        primMST(graph);
    }
}
