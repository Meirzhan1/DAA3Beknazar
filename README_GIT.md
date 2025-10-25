# Git Workflow Guide for Assignment 3 Submission

Recommended workflow (example):

```bash
# clone repo
git clone <your-repo-url>
cd your-repo

# create a branch for the assignment
git checkout -b feature/assignment3-mst

# add files
git add src/main/java/org/example/*.java src/main/resources/assign_3_input.json README.md

# commit with descriptive message
git commit -m "feat(assignment3): add Prim and Kruskal MST implementations, input datasets and tests"

# push branch
git push origin feature/assignment3-mst

# create Pull Request on GitHub and merge after review
```

Recommended commit messages (examples):
- feat: add Graph and Edge classes
- feat: implement PrimAlgorithm with PQ
- feat: implement KruskalAlgorithm with DSU
- test: add comprehensive JUnit tests (connected, acyclic, disconnected)
- chore: add datasets (10 small, 10 medium, 12 large)
- docs: update README with comparison and instructions

For submissions, ensure at least 5-7 commits showing progressive work. Optionally enable GitHub Pages for README display.
