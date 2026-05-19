import java.util.*;

public class DepthFirstSearch<V> extends Search<V> {

    public DepthFirstSearch(Graph<V> graph, V sourceData) {
        super(sourceData);
        Vertex<V> startVertex = graph.getVertex(sourceData);
        if (startVertex != null) {
            Set<Vertex<V>> visited = new HashSet<>();
            dfs(startVertex, visited);
        }
    }

    private void dfs(Vertex<V> current, Set<Vertex<V>> visited) {
        visited.add(current);


        List<Vertex<V>> neighbors = new ArrayList<>(current.getAdjacentVertices().keySet());
        neighbors.sort(Comparator.comparing(v -> v.getData().toString()));

        for (Vertex<V> neighbor : neighbors) {
            if (!visited.contains(neighbor)) {
                edgeTo.put(neighbor.getData(), current.getData());
                dfs(neighbor, visited);
            }
        }
    }
}