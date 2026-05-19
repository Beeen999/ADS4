import java.util.*;

public abstract class Search<V> {
    protected V sourceData;

    protected Map<V, V> edgeTo;

    public Search(V sourceData) {
        this.sourceData = sourceData;
        this.edgeTo = new HashMap<>();
    }

    public boolean hasPathTo(V targetData) {
        return edgeTo.containsKey(targetData) || targetData.equals(sourceData);
    }

    public Iterable<V> pathTo(V targetData) {
        if (!hasPathTo(targetData)) return Collections.emptyList();

        LinkedList<V> path = new LinkedList<>();
        for (V x = targetData; x != null; x = edgeTo.get(x)) {
            path.addFirst(x);
            if (x.equals(sourceData)) break;
        }
        return path;
    }
}