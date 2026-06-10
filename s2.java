 import java.util.*;

public class s2 {

    static final int INF = Integer.MAX_VALUE;

    public static void primMST(int[][] graph, int V) {

        int[] key = new int[V];        // Minimum weight
        int[] parent = new int[V];     // Store MST
        boolean[] mstSet = new boolean[V];

        Arrays.fill(key, INF);
        key[0] = 0;        // Start from vertex 0
        parent[0] = -1;

        for (int count = 0; count < V - 1; count++) {

            int u = minKey(key, mstSet, V);
            mstSet[u] = true;

            for (int v = 0; v < V; v++) {

                if (graph[u][v] != 0 && !mstSet[v] &&
                        graph[u][v] < key[v]) {

                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        int totalCost = 0;

        System.out.println("\nEdges in Minimum Spanning Tree:");
        for (int i = 1; i < V; i++) {
            System.out.println(parent[i] + " - " + i + " : " + graph[i][parent[i]]);
            totalCost += graph[i][parent[i]];
        }

        System.out.println("Total Minimum Cost: " + totalCost);
    }

    // Find vertex with minimum key
    public static int minKey(int[] key, boolean[] mstSet, int V) {
        int min = INF, minIndex = -1;

        for (int i = 0; i < V; i++) {
            if (!mstSet[i] && key[i] < min) {
                min = key[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of stations (vertices): ");
        int V = sc.nextInt();

        int[][] graph = new int[V][V];

        System.out.println("Enter adjacency matrix (0 if no connection):");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        long start = System.nanoTime();

        primMST(graph, V);

        long end = System.nanoTime();

        System.out.println("\nExecution Time: " + (end - start) + " ns");

        sc.close();
    }
}
 
    

