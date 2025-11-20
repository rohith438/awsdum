// A Java program for Dijkstra's single source shortest path algorithm.
// The program is for adjacency matrix representation of the graph
import java.util.*;
import java.io.*;

class Solution {
    static int V;

    // Print the constructed distance array
    void printSolution(int dist[], int src) {
        System.out.println("Vertex \t Distance from Source " + src);
        for (int i = 0; i < V; i++)
            System.out.println(i + " \t " + dist[i]);
    }

    // Find vertex with minimum distance value, from the set of vertices not yet visited
    int minDistance(int dist[], boolean visited[]) {
        int min = Integer.MAX_VALUE, min_index = -1;
        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                min_index = v;
            }
        }
        return min_index;
    }

    // Function that implements Dijkstra's algorithm
    void dijkstra(int graph[][], int src) {
        int[] dist = new int[V];       // shortest distance array
        boolean[] visited = new boolean[V]; // visited[] keeps track of processed vertices

        // Step 1: Initialize distances
        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }
        dist[src] = 0; // distance from source to itself = 0

        // Step 2: Relax all vertices
        for (int count = 0; count < V - 1; count++) {
            // Pick the minimum distance vertex not yet processed
            int u = minDistance(dist, visited);
            visited[u] = true;

            // Update dist[] for neighbors of u
            for (int v = 0; v < V; v++) {
                // Conditions:
                // 1. v is not visited
                // 2. There is an edge u-v (graph[u][v] != 0)
                // 3. dist[u] is not infinity
                // 4. dist[u] + weight(u,v) < dist[v]
                if (!visited[v] && graph[u][v] != 0 && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        // print the constructed distance array
        printSolution(dist, src);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        V = r;
        int[][] graph = new int[r][r];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++)
                graph[i][j] = sc.nextInt();
        }
        Solution t = new Solution();
        int srcVertex = sc.nextInt();
        t.dijkstra(graph, srcVertex);
    }
}
