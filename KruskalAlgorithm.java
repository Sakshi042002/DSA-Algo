package ass1;

import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;

    // Constructor to initialize an edge
    public Edge(int src, int dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    // Compare edges based on weight
    @Override
    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

class Graph {
    int vertices, edges; // Number of vertices and edges
    List<Edge> edgeList; // List to store all edges

    // Constructor
    public Graph(int vertices, int edges) {
        this.vertices = vertices;
        this.edges = edges;
        edgeList = new ArrayList<>();
    }

    // Add edge to the graph
    public void addEdge(int src, int dest, int weight) {
        edgeList.add(new Edge(src, dest, weight));
    }

    // Find method for Union-Find with path compression
    private int find(int[] parent, int vertex) {
        if (parent[vertex] != vertex) {
            parent[vertex] = find(parent, parent[vertex]); // Path compression
        }
        return parent[vertex];
    }

    // Union method for Union-Find with rank optimization
    private void union(int[] parent, int[] rank, int u, int v) {
        int rootU = find(parent, u);
        int rootV = find(parent, v);

        if (rootU != rootV) {
            if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }
        }
    }

    // Kruskal's Algorithm to find the Minimum Spanning Tree (MST)
    public void kruskalMST() {
        // Step 1: Sort all edges in non-decreasing order of their weight
        Collections.sort(edgeList);

        // Arrays to store parent and rank for Union-Find
        int[] parent = new int[vertices];
        int[] rank = new int[vertices];

        // Initialize parent and rank
        for (int i = 0; i < vertices; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        List<Edge> mst = new ArrayList<>(); // To store edges in MST
        int mstWeight = 0;

        // Step 2: Process edges
        for (Edge edge : edgeList) {
            int rootU = find(parent, edge.src);
            int rootV = find(parent, edge.dest);

            // If including this edge does not form a cycle
            if (rootU != rootV) {
                mst.add(edge);
                mstWeight += edge.weight;
                union(parent, rank, rootU, rootV);
            }

            // Stop if MST contains V-1 edges
            if (mst.size() == vertices - 1) break;
        }

        // Print the MST
        System.out.println("Edges in the Minimum Spanning Tree:");
        for (Edge edge : mst) {
            System.out.println("Edge: " + edge.src + " - " + edge.dest + " | Weight: " + edge.weight);
        }
        System.out.println("Total Weight of MST: " + mstWeight);
    }
}

public class KruskalAlgorithm {
    public static void main(String[] args) {
        int vertices = 4; // Number of vertices
        int edges = 5;    // Number of edges

        Graph graph = new Graph(vertices, edges);

        // Adding edges to the graph
        graph.addEdge(0, 1, 16);
        graph.addEdge(0, 2, 10);
        graph.addEdge(0, 3, 1);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 14);
        graph.addEdge(1, 2, 16);

        // Find and print the Minimum Spanning Tree
        graph.kruskalMST();
    }
}

