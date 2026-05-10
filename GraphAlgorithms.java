import java.util.*;

public class GraphAlgorithms {
    // Список смежности: Ключ - узел, Значение - список его соседей
    private Map<String, List<String>> adjList = new LinkedHashMap<>();

    public void addEdge(String node, String... neighbors) {
        adjList.put(node, Arrays.asList(neighbors));
    }

    // Task 1: Алгоритм поиска в глубину (DFS)
    public void dfs(String start) {
        Set<String> visited = new LinkedHashSet<>();
        System.out.println("--- Task 1: DFS Traversal ---");
        System.out.print("Order of visitation: ");
        dfsRecursive(start, visited);
        System.out.println("\n");
    }

    private void dfsRecursive(String current, Set<String> visited) {
        visited.add(current);
        System.out.print(current + " ");
        for (String neighbor : adjList.getOrDefault(current, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    // Task 2: Алгоритм поиска в ширину (BFS)
    public void bfs(String start) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();

        System.out.println("--- Task 2: BFS Traversal ---");
        System.out.print("Order of visitation: ");

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");

            for (String neighbor : adjList.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println("\n");
    }

    public static void main(String[] args) {
        GraphAlgorithms graph = new GraphAlgorithms();
        // Заполняем данные из Task 1
        graph.addEdge("A", "C", "B", "D");
        graph.addEdge("B", "A", "C", "E", "G");
        graph.addEdge("C", "A", "B", "D");
        graph.addEdge("D", "C", "A");
        graph.addEdge("E", "G", "F", "B");
        graph.addEdge("F", "G", "E");
        graph.addEdge("G", "F", "B");

        graph.dfs("A"); // Выполняем Task 1
        graph.bfs("A"); // Выполняем Task 2
    }
}