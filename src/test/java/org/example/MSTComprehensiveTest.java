package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class MSTComprehensiveTest {

    private boolean isConnected(List<String> nodes, List<Edge> mstEdges) {
        Map<String, List<String>> adj = new HashMap<>();
        for (String n : nodes) adj.put(n, new ArrayList<>());
        for (Edge e : mstEdges) {
            adj.get(e.from).add(e.to);
            adj.get(e.to).add(e.from);
        }
        // BFS from first node
        Set<String> visited = new HashSet<>();
        Deque<String> dq = new ArrayDeque<>();
        dq.add(nodes.get(0));
        visited.add(nodes.get(0));
        while (!dq.isEmpty()) {
            String u = dq.poll();
            for (String v : adj.get(u)) {
                if (!visited.contains(v)) {
                    visited.add(v);
                    dq.add(v);
                }
            }
        }
        return visited.size() == nodes.size();
    }

    private boolean containsCycle(List<String> nodes, List<Edge> mstEdges) {
        if (mstEdges.size() != nodes.size()-1) return true;
        Map<String, String> parent = new HashMap<>();
        for (String n : nodes) parent.put(n, n);
        java.util.function.Function<String, String> find = new java.util.function.Function<String, String>() {
            @Override public String apply(String v) {
                String p = parent.get(v);
                if (p.equals(v)) return v;
                String root = this.apply(p);
                parent.put(v, root);
                return root;
            }
        };
        for (Edge e : mstEdges) {
            String a = find.apply(e.from);
            String b = find.apply(e.to);
            if (a.equals(b)) return true;
            parent.put(a, b);
        }
        return false;
    }

    @Test
    void comprehensiveTestOnProvidedGraphs() {
        List<String> nodes = Arrays.asList("A","B","C","D","E");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",4),
                new Edge("A","C",3),
                new Edge("B","C",2),
                new Edge("B","D",5),
                new Edge("C","D",7),
                new Edge("C","E",8),
                new Edge("D","E",6)
        );
        Graph g = new Graph(nodes, edges);
        MSTResult prim = PrimAlgorithm.findMST(g);
        MSTResult kruskal = KruskalAlgorithm.findMST(g);

        // a. total cost identical
        assertEquals(prim.totalCost, kruskal.totalCost);

        // b. number of edges = V-1
        assertEquals(nodes.size()-1, prim.mstEdges.size());
        assertEquals(nodes.size()-1, kruskal.mstEdges.size());

        // c. acyclic
        assertFalse(containsCycle(nodes, prim.mstEdges));
        assertFalse(containsCycle(nodes, kruskal.mstEdges));

        // d. connected
        assertTrue(isConnected(nodes, prim.mstEdges));
        assertTrue(isConnected(nodes, kruskal.mstEdges));

        // e. operations and time non-negative
        assertTrue(prim.operationsCount >= 0);
        assertTrue(kruskal.operationsCount >= 0);
        assertTrue(prim.executionTimeMs >= 0);
        assertTrue(kruskal.executionTimeMs >= 0);
    }

    @Test
    void disconnectedGraphHandledGracefully() {
        List<String> nodes = Arrays.asList("A","B","C","D");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",1),
                new Edge("C","D",2)
        );
        Graph g = new Graph(nodes, edges);
        MSTResult prim = PrimAlgorithm.findMST(g);
        MSTResult kruskal = KruskalAlgorithm.findMST(g);

        // For a disconnected graph, algorithms should not return a full MST (V-1 edges)
        assertTrue(prim.mstEdges.size() < nodes.size()-1);
        assertTrue(kruskal.mstEdges.size() < nodes.size()-1);
    }

    @Test
    void deterministicResultsForSameInput() {
        List<String> nodes = Arrays.asList("A","B","C","D","E");
        List<Edge> edges = Arrays.asList(
                new Edge("A","B",4),
                new Edge("A","C",3),
                new Edge("B","C",2),
                new Edge("B","D",5),
                new Edge("C","D",7),
                new Edge("C","E",8),
                new Edge("D","E",6)
        );
        Graph g1 = new Graph(nodes, edges);
        Graph g2 = new Graph(new ArrayList<>(nodes), new ArrayList<>(edges));

        MSTResult prim1 = PrimAlgorithm.findMST(g1);
        MSTResult prim2 = PrimAlgorithm.findMST(g2);
        MSTResult kruskal1 = KruskalAlgorithm.findMST(g1);
        MSTResult kruskal2 = KruskalAlgorithm.findMST(g2);

        assertEquals(prim1.totalCost, prim2.totalCost);
        assertEquals(kruskal1.totalCost, kruskal2.totalCost);

        // operation counts should be non-negative and consistent
        assertEquals(prim1.operationsCount, prim2.operationsCount);
        assertEquals(kruskal1.operationsCount, kruskal2.operationsCount);
    }
}
