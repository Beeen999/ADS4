public class UnweightedGraph<V> extends Graph<V> {

    public UnweightedGraph(boolean directed) {
        super(directed);
    }

    public void addEdge(V sourceData, V destData) {
        addVertex(sourceData);
        addVertex(destData);

        Vertex<V> source = getVertex(sourceData);
        Vertex<V> dest = getVertex(destData);


        source.addAdjacentVertex(dest, 1.0);
        dest.addAdjacentVertex(source, 1.0);
    }
}