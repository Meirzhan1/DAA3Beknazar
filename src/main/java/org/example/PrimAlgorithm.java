package org.example;

import java.util.*;

public class PrimAlgorithm {
    public static MSTResult findMST(Graph graph) {
        long start = System.nanoTime();
        Map<String, List<Edge>> adj = graph.toAdjacencyList();
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        List<Edge> mstEdges = new ArrayList<>();
        int operations = 0;

        String startNode = graph.nodes.get(0);
        visited.add(startNode);
        pq.addAll(adj.get(startNode));

        while (!pq.isEmpty() && mstEdges.size() < graph.nodes.size() - 1) {
            Edge e = pq.poll();
            operations++;
            if (visited.contains(e.to)) continue;
            visited.add(e.to);
            mstEdges.add(e);
            pq.addAll(adj.get(e.to));
        }

        long end = System.nanoTime();
        int totalCost = mstEdges.stream().mapToInt(ed -> ed.weight).sum();
        double timeMs = (end - start) / 1e6;
        return new MSTResult(mstEdges, totalCost, operations, timeMs);
    }
}
