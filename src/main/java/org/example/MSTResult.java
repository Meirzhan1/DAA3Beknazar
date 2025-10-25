package org.example;

import java.util.List;

public class MSTResult {
    public List<Edge> mstEdges;
    public int totalCost;
    public int operationsCount;
    public double executionTimeMs;

    public MSTResult(List<Edge> mstEdges, int totalCost, int operationsCount, double executionTimeMs) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.executionTimeMs = executionTimeMs;
    }
}
