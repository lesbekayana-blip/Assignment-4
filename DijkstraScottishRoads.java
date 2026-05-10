import java.util.*;

public class DijkstraScottishRoads {
    // Класс для представления ребра (дороги) с весом
    static class Edge {
        String target;
        int weight;
        Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        // Описываем карту дорог из Task 4
        Map<String, List<Edge>> roads = new HashMap<>();
        roads.put("Edinburgh", Arrays.asList(new Edge("Stirling", 50), new Edge("Perth", 100), new Edge("Glasgow", 70)));
        roads.put("Stirling", Arrays.asList(new Edge("Perth", 40), new Edge("Glasgow", 50), new Edge("Edinburgh", 50)));
        roads.put("Perth", Arrays.asList(new Edge("Dundee", 60), new Edge("Stirling", 40), new Edge("Edinburgh", 100)));
        roads.put("Glasgow", Arrays.asList(new Edge("Stirling", 50), new Edge("Edinburgh", 70)));
        roads.put("Dundee", Arrays.asList(new Edge("Perth", 60)));

        String start = "Edinburgh";
        String target = "Dundee";

        // Алгоритм Дейкстры
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> predecessors = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (String city : roads.keySet()) distances.put(city, Integer.MAX_VALUE);
        distances.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();
            if (current.equals(target)) break;

            for (Edge edge : roads.get(current)) {
                int newDist = distances.get(current) + edge.weight;
                if (newDist < distances.get(edge.target)) {
                    distances.put(edge.target, newDist);
                    predecessors.put(edge.target, current);
                    pq.add(edge.target);
                }
            }
        }

        // Вывод результата для Task 4 и 5
        System.out.println("--- Task 4 & 5: Shortest Path ---");
        System.out.println("Shortest distance from " + start + " to " + target + " is: " + distances.get(target));

        List<String> path = new ArrayList<>();
        for (String step = target; step != null; step = predecessors.get(step)) path.add(step);
        Collections.reverse(path);

        System.out.println("Optimal Path: " + String.join(" -> ", path));
    }
}