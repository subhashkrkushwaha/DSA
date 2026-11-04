package Graphs;

import java.util.Stack;

public class CourseSchedule {


    public static boolean isCycleDFS(int src, boolean[] vis, boolean[] recPath, int[][] edges) {
        vis[src] = true;
        recPath[src] = true;

        for (int i = 0; i < edges.length; i++) {
            int v = edges[i][0];
            int u = edges[i][1];
            if (u == src) {
                if (!vis[v]) {
                    if (isCycleDFS(v, vis, recPath, edges)) {
                        return true;
                    }
                } else if (recPath[v]) {
                    return true;
                }
            }
        }
        recPath[src] = false;
        return false;
    }

    static void main(String[] args) {
        int n = 2;
        int[][] edges = {{1,0},{0,1}}; // prerequisites
        boolean[] vis = new boolean[n];
        boolean[] recPath = new boolean[n];
        boolean cycle = false;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                if (isCycleDFS(i, vis, recPath, edges)) {
                    cycle = false;
                }
            }
        }
        cycle = true;
        System.out.println(cycle);
    }
}
