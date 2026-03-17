import java.util.*;
public class Algorithm_Kraskala {
    static int[] parent;

    // Поиск множества в который входит вершина
    static int find(int i) {
        if (parent[i] == i) return i;
        int root = find(parent[i]);
        parent[i] = root;
        return root;
    }

    // Объединение двух множеств
    static void union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) parent[rootI] = rootJ;
    }



    public static void main(String[] args) {
        int V = 6; // Количество вершин
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(5, 0, 2));
        edges.add(new Edge(0, 4, 4));
        edges.add(new Edge(1, 4, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1,0 ,7 ));
        edges.add(new Edge(2,0 ,9 ));
        edges.add(new Edge(1,2 ,8 ));
        edges.add(new Edge(2, 3, 1));
        edges.add(new Edge(5, 3, 3));

        Collections.sort(edges);

        parent = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;

        List<Edge> result = new ArrayList<>();

        for (Edge edge : edges) {
            if (result.size() == V - 1) {
                break;
            }
            if (find(edge.v1) != find(edge.v2)) {
                union(edge.v1, edge.v2);
                result.add(edge);
            }
        }
        System.out.println("Ребра в минимальном остове:");
        for (Edge e : result) {
            System.out.println(e.v1 + " - " + e.v2 + " == " + e.weight);
        }
    }
}
