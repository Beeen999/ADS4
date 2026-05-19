import java.util.*;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(Graph<V> graph, V sourceData) {
        super(sourceData);
        bfs(graph, sourceData);
    }

    private void bfs(Graph<V> graph, V startData) {
        Queue<Vertex<V>> queue = new LinkedList<>();
        Set<Vertex<V>> visited = new HashSet<>();

        Vertex<V> startVertex = graph.getVertex(startData);
        if (startVertex == null) return;

        queue.add(startVertex);
        visited.add(startVertex);

        while (!queue.isEmpty()) {
            Vertex<V> current = queue.poll();


            List<Vertex<V>> neighbors = new ArrayList<>(current.getAdjacentVertices().keySet());
            neighbors.sort(Comparator.comparing(v -> v.getData().toString()));

            for (Vertex<V> neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    edgeTo.put(neighbor.getData(), current.getData());
                    queue.add(neighbor);
                }
            }
        }
    }
}
