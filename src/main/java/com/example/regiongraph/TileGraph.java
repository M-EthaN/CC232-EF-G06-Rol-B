package com.example.regiongraph;

public class TileGraph {
    private static final class AdjNode {
        final int to;
        AdjNode next;

        AdjNode(int to, AdjNode next) {
            this.to = to;
            this.next = next;
        }
    }

    private final int vertexCount;
    private final AdjNode[] adjList;
    private final boolean[][] adjMatrix;

    public TileGraph(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Cantidad de vértices inválida: " + vertexCount);
        }
        this.vertexCount = vertexCount;
        this.adjList = new AdjNode[vertexCount];
        this.adjMatrix = new boolean[vertexCount][vertexCount];
    }

    public void addEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        if (u == v || adjMatrix[u][v]) {
            return;
        }
        adjMatrix[u][v] = true;
        adjMatrix[v][u] = true;
        adjList[u] = new AdjNode(v, adjList[u]);
        adjList[v] = new AdjNode(u, adjList[v]);
    }

    public boolean hasEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        return adjMatrix[u][v];
    }

    public int vertexCount() {
        return vertexCount;
    }

    private void checkVertex(int u) {
        if (u < 0 || u >= vertexCount) {
            throw new IndexOutOfBoundsException("Vértice fuera de rango: " + u);
        }
    }
}
