
package Graphs;

import java.util.*;

public class TopSorting62 {

    static class Edge {
        int src;
        int dis;
        public Edge(int src, int dis) {
            this.src = src;
            this.dis = dis;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));
    }

    public static void toSort(ArrayList<Edge>[] graph, int V) {

        // Step 1: Calculate indegree
        int[] indeg = new int[V];
        for (int u = 0; u < V; u++) {
            for (Edge e : graph[u]) {
                indeg[e.dis]++;
            }
        }
        // Step 2: Add vertices with indegree 0
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++){
            if (indeg[i] == 0){
                q.add(i);
            }
        }
        // Step 3: BFS
        ArrayList<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {
            int curr = q.remove();
            res.add(curr);
            for (Edge e : graph[curr]) {
                indeg[e.dis]--;
                if (indeg[e.dis] == 0) {
                    q.add(e.dis);
                }
            }
        }
        // Step 4: Print result
        if (res.size() != V) {
            System.out.println("Cycle detected! Topological sorting not possible.");
        } else {
            for (int val : res) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int V = 6;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        toSort(graph, V);
    }
}
