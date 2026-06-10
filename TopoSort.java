import java.util.*;

public class TopoSort {

    static Map<String, List<String>> graph = new HashMap<>();
    static Set<String> visited = new HashSet<>();
    static Stack<String> stack = new Stack<>();

    static void addEdge(String u, String v) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.putIfAbsent(v, new ArrayList<>());
        graph.get(u).add(v);
    }

    static void dfs(String node) {
        visited.add(node);

        for (String next : graph.get(node)) {
            if (!visited.contains(next)) {
                dfs(next);
            }
        }

        stack.push(node);
    }

    static void topoSort() {
        for (String node : graph.keySet()) {
            if (!visited.contains(node)) {
                dfs(node);
            }
        }

        System.out.println("\nOrder:");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of activities: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter activity names:");
        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            graph.putIfAbsent(name, new ArrayList<>());
        }

        System.out.print("Enter number of dependencies: ");
        int e = sc.nextInt();

        System.out.println("Enter dependencies (A B means A → B):");
        for (int i = 0; i < e; i++) {
            String u = sc.next();
            String v = sc.next();
            addEdge(u, v);
        }

        topoSort();

        sc.close();
    }
}