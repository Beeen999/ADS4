public class WeightedGraph<V> extends Graph<V> {

    public WeightedGraph(boolean directed) {
        super(directed);
    }

    public void addEdge(V sourceData, V destData, double weight) {
        addVertex(sourceData);
        addVertex(destData);

        Vertex<V> source = getVertex(sourceData);
        Vertex<V> dest = getVertex(destData);


        source.addAdjacentVertex(dest, weight);
        dest.addAdjacentVertex(source, weight);
    }
}
