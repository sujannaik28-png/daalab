import java.util.*;

public class Dijkstra {

    static final int INF = Integer.MAX_VALUE;

    static int min(int[] dist, boolean[] visited, int n) {
        int m = INF, index = -1;

        for (int i = 0; i < n; i++) {
            if (!visited[i] && dist[i] < m) {
                m = dist[i];
                index = i;
            }
        }
        return index;
    }

    static void findShortest(int[][] g, int n, int src) {

        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int i = 0; i < n - 1; i++) {

            int u = min(dist, visited, n);
            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visited[v] && g[u][v] != 0) {
                    if (dist[u] + g[u][v] < dist[v]) {
                        dist[v] = dist[u] + g[u][v];
                    }
                }
            }
        }

        System.out.println("\nShortest distances:");
        for (int i = 0; i < n; i++) {
            System.out.println(src + " → " + i + " = " + dist[i]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int n = sc.nextInt();

        int[][] g = new int[n][n];

        System.out.println("Enter matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                g[i][j] = sc.nextInt();

        System.out.print("Enter source: ");
        int src = sc.nextInt();

        // ⏱️ Start time
        //long start = System.nanoTime();

        findShortest(g, n, src);

        // ⏱️ End time
        //long end = System.nanoTime();

        //System.out.println("\nExecution Time: " + (end - start) + " ns");

        sc.close();
    }
}