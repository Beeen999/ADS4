import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<V, Double> distTo;
    private PriorityQueue<Node> pq;

    private class Node implements Comparable<Node> {
        Vertex<V> vertex;
        double distance;

        Node(Vertex<V> vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }


        public int compareTo(Node other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    public DijkstraSearch(Graph<V> graph, V sourceData) {
        super(sourceData);
        distTo = new HashMap<>();
        pq = new PriorityQueue<>();

        for (Vertex<V> v : graph.getVertices()) {
            distTo.put(v.getData(), Double.POSITIVE_INFINITY);
        }
        distTo.put(sourceData, 0.0);

        Vertex<V> startVertex = graph.getVertex(sourceData);
        if (startVertex != null) {
            pq.add(new Node(startVertex, 0.0));
        }

        while (!pq.isEmpty()) {
            Node minNode = pq.poll();
            Vertex<V> current = minNode.vertex;

            if (minNode.distance > distTo.get(current.getData())) continue;


            List<Map.Entry<Vertex<V>, Double>> entries = new ArrayList<>(current.getAdjacentVertices().entrySet());
            entries.sort(Comparator.comparing(entry -> entry.getKey().getData().toString()));

            for (Map.Entry<Vertex<V>, Double> entry : entries) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDist = distTo.get(current.getData()) + weight;

                if (newDist < distTo.getOrDefault(neighbor.getData(), Double.POSITIVE_INFINITY)) {
                    distTo.put(neighbor.getData(), newDist);
                    edgeTo.put(neighbor.getData(), current.getData());
                    pq.add(new Node(neighbor, newDist));
                }
            }
        }
    }
}