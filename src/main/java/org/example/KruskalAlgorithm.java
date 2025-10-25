package org.example;

import java.util.*;

public class KruskalAlgorithm {
    static class DSU {
        Map<String, String> parent = new HashMap<>();
        void makeSet(String v) { parent.put(v, v); }
        String find(String v) { return parent.get(v).equals(v) ? v : find(parent.get(v)); }
        void union(String a, String b) { parent.put(find(a), find(b)); }
    }

    public static MSTResult findMST(Graph graph) {
        long start = System.nanoTime();
        List<Edge> edges = new ArrayList<>(graph.edges);
        edges.sort(Comparator.comparingInt(e -> e.weight));
        DSU dsu = new DSU();
        for (String n : graph.nodes) dsu.makeSet(n);

        List<Edge> mst = new ArrayList<>();
        int ops = 0;

        for (Edge e : edges) {
            ops++;
            if (!dsu.find(e.from).equals(dsu.find(e.to))) {
                dsu.union(e.from, e.to);
                mst.add(e);
            }
        }

        long end = System.nanoTime();
        int totalCost = mst.stream().mapToInt(ed -> ed.weight).sum();
        double timeMs = (end - start) / 1e6;
        return new MSTResult(mst, totalCost, ops, timeMs);
    }
}
