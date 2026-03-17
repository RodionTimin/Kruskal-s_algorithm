import java.util.*;
import java.io.*;

public class KraskalTest {
    static int[] parent;
    static long iterations = 0; // Глобальный счетчик итераций

    public static void main(String[] args) throws FileNotFoundException {
        File folder = new File("input_data2");
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        System.out.println("Edges;Iterations;Time(ns)");

        for (File file : files) {
            List<Edge> edges = new ArrayList<>();
            Scanner sc = new Scanner(file);
            int V = sc.nextInt();
            int E = sc.nextInt();
            for (int i = 0; i < E; i++) {
                if (sc.hasNextInt()) {
                    edges.add(new Edge(sc.nextInt(), sc.nextInt(), sc.nextInt()));
                }
            }
            sc.close();


            iterations = 0;
            long startTime = System.nanoTime();

            runKruskal(V, edges);

            long endTime = System.nanoTime();
            long duration = endTime - startTime;


            //System.out.println(edges.size() + ";" + iterations + ";" + duration);
            System.out.println(edges.size() + ";" + iterations + ";" + duration);
        }
    }

    public static void runKruskal(int V, List<Edge> edges) {
        int edgesInMst = 0;
        int[] rank = new int[V];
        Collections.sort(edges);
        iterations += (long) (edges.size() * (Math.log(edges.size()) / Math.log(2)));

        parent = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
            iterations++;

        }
        for (Edge edge : edges) {
            iterations++;
            int rootV1 = find(edge.v1);
            int rootV2 = find(edge.v2);
            if (rootV1 != rootV2) {
                if (rootV1 != rootV2) {
                    if (rank[rootV1] < rank[rootV2]) {
                        parent[rootV1] = rootV2;
                    } else if (rank[rootV1] > rank[rootV2]) {
                        parent[rootV2] = rootV1;
                    } else {
                        parent[rootV1] = rootV2;
                        rank[rootV2]++;
                    }
                }


                if (edgesInMst == V - 1) break;
            }
        }
    }

    static int find(int i) {
        if (parent[i] == i) return i;
        int root = find(parent[i]);
        parent[i] = root;
        return root;
    }
}
