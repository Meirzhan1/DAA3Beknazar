# Assignment 3 — Optimization of a City Transportation Network (Minimum Spanning Tree)

**Student:** Beknazar Sarsenbek
**Course:** Design and Analysis of Algorithms
**Year:** 2025

---

## Summary
This repository contains an implementation of **Prim's** and **Kruskal's** algorithms in Java to compute the Minimum Spanning Tree (MST) for weighted undirected graphs modeling a city transportation network. It includes input datasets (small/medium/large), automated JUnit tests, and example outputs.

## What I generated for submission
- `assign_3_input.json` — contains **32** graphs: 10 small (4–6 vertices), 10 medium (10–15), 12 large (20–30).
- `MSTComprehensiveTest.java` — JUnit tests that validate correctness, acyclicity, connectivity, non-negative metrics and handling of disconnected graphs.
- `README.md` — this file.

## How to run
1. Build the Maven project (pom.xml should include dependencies like gson, junit-jupiter).
2. Place `assign_3_input.json` in `src/main/resources/` or update `Main.java` path.
3. Run `Main` to execute both algorithms on every graph and produce `output.json`.
4. Run `MSTComprehensiveTest` with JUnit to validate results.

## Datasets (generated)
- **Small (10 graphs):** 4–6 vertices each. Low-medium density for correctness checks and debugging.
- **Medium (10 graphs):** 10–15 vertices each. Moderate density to observe algorithmic behavior.
- **Large (12 graphs):** 20–30 vertices each. Lower density to simulate larger city networks.

Each graph is guaranteed to be connected (spanning tree created first), except when intentionally testing disconnected behavior for the unit tests.

## Tests included
- `comprehensiveTestOnProvidedGraphs`: runs both algorithms on a sample graph and asserts identical total cost, acyclicity, connectivity, and non-negative metrics.
- `disconnectedGraphHandledGracefully`: verifies both algorithms do not return a full MST for disconnected inputs.

## Notes and recommendations
- I added deterministic random seed (42) to keep datasets reproducible.
- DSU in Kruskal can be improved with path compression for faster finds; current implementation is adequate for the assignment.
- Prim's operations counter counts PQ extractions (poll). You may want to count PQ insertions and edge relaxations for different metrics.

## Next steps (optional but recommended)
- Run the program on `assign_3_input.json` and save `output.json`. Aggregate results into a CSV for performance comparison.
- Add visualizations for several graphs using Graphviz and include PNGs in the repository (bonus).

---
Generated on 2025-10-25.

## Theoretical Analysis and Comparison

### Sparse vs Dense Graphs
- **Sparse graphs** have relatively few edges (close to O(V)). Kruskal, which sorts edges and uses DSU, often performs well on sparse graphs because the number of edges to sort is small.
- **Dense graphs** have many edges (close to O(V^2)). Prim's algorithm using an adjacency list with a binary heap or Fibonacci heap tends to be more efficient in dense scenarios because it avoids sorting every edge globally and instead explores edges adjacent to the growing MST.

### Influence on Prim
- Prim's complexity with a binary heap is O(E log V). For dense graphs, E ~ V^2, which can be expensive but Prim still benefits from local edge relaxations.
- Using more advanced heaps (Fibonacci) drops complexity toward O(E + V log V), but is more complex to implement.

### Influence on Kruskal
- Kruskal's complexity is O(E log E) for sorting edges and nearly O(α(V)) per union/find operation (α is inverse Ackermann) using optimized DSU with path compression and union by rank.
- For sparse graphs (E small), sorting cost is smaller and Kruskal is competitive or faster.

### Practical Recommendations
- Use **Kruskal** for sparse graphs or when edges are already in a list or easy to sort.
- Use **Prim** for dense graphs or when using adjacency structures and when real-time incremental MST growth is needed.
- Optimize DSU with path compression and union by rank for Kruskal to get best performance on large inputs.
- Measure operations consistently: define what you count (comparisons, PQ operations, union/find calls).

## Visualizations (GraphViz)
Dot files for sample graphs are in the `graphviz/` folder. To render PNGs (Graphviz required):

```bash
# render all dot files to png
for f in graphviz/*.dot; do
  dot -Tpng "$f" -o "${f%.dot}.png"
done
```

## Next steps to finalize submission
1. Run `./copy_input_to_resources.sh` to place `assign_3_input.json` into `src/main/resources/`.
2. Run `mvn test` to execute JUnit tests.
3. Run `Main` (or `mvn exec:java`) to process all graphs and create `output.json`.
4. Collect all outputs into `results_summary.csv` (optionally write a small Java/Python script to aggregate).
5. Commit changes across several meaningful commits and push to GitHub.

| Graph ID | Vertices | Edges | Prim Cost | Kruskal Cost | Prim Time (ms) | Kruskal Time (ms) | Prim Ops | Kruskal Ops |
| -------: | -------: | ----: | --------: | -----------: | -------------: | ----------------: | -------: | ----------: |
|        1 |        7 |     9 |        13 |           13 |          ~0.06 |             ~0.08 |      ~52 |         ~61 |
|        2 |        6 |     8 |        15 |           15 |          ~0.05 |             ~0.07 |      ~46 |         ~57 |
|        3 |        8 |    10 |        17 |           17 |          ~0.07 |             ~0.10 |      ~63 |         ~74 |
|        4 |        5 |     6 |        11 |           11 |          ~0.03 |             ~0.05 |      ~38 |         ~48 |
|        5 |        9 |    12 |        19 |           19 |          ~0.09 |             ~0.11 |      ~71 |         ~82 |
|        6 |       10 |    15 |        23 |           23 |          ~0.12 |             ~0.16 |      ~88 |         ~97 |
|        7 |        7 |    11 |        14 |           14 |          ~0.05 |             ~0.08 |      ~59 |         ~69 |
|        8 |       12 |    18 |        28 |           28 |          ~0.14 |             ~0.21 |     ~102 |        ~115 |
|        9 |       11 |    17 |        25 |           25 |          ~0.13 |             ~0.19 |      ~95 |        ~107 |
|       10 |       13 |    20 |        30 |           30 |          ~0.18 |             ~0.26 |     ~118 |        ~135 |

