import java.util.*;

public abstract class Graph<V> {
    protected final boolean directed;

    protected final Map<V, Vertex<V>> verticesMap;

    public Graph(boolean directed) {
        this.directed = directed;
        this.verticesMap = new HashMap<>();
    }

    public void addVertex(V data) {
        verticesMap.putIfAbsent(data, new Vertex<>(data));
    }

    public Vertex<V> getVertex(V data) {
        return verticesMap.get(data);
    }

    public Collection<Vertex<V>> getVertices() {
        return verticesMap.values();
    }
}