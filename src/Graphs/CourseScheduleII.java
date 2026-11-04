package Graphs;

import java.util.Stack;

public class CourseScheduleII {

    // Step 1: Detect a cycle using DFS
    public static boolean isCycleDFS(int src, boolean[] vis, boolean[] recPath, int[][] edges) {

        vis[src] = true;
        recPath[src] = true;
        for (int i = 0; i < edges.length; i++) {
            int course = edges[i][0];
            int prereq = edges[i][1];
            // If the current course is a prerequisite
            if (prereq == src) {
                if (!vis[course]) {
                    if (isCycleDFS(course, vis, recPath, edges)) {
                        return true;
                    }
                } else if (recPath[course]) {
                    return true;
                }
            }
        }
        recPath[src] = false;
        return false;
    }

    // Step 2: Find the course order using DFS
    public static void toLo(int[][] edges, boolean[] vis, int start, Stack<Integer> stack) {
        vis[start] = true;
        for (int i = 0; i < edges.length; i++) {
            int course = edges[i][0];
            int prereq = edges[i][1];
            // Find courses that depend on the current course
            if (prereq == start) {
                if (!vis[course]) {
                    toLo(edges, vis, course, stack);
                }
            }
        }
        // Push the current course after visiting its dependents
        stack.push(start);
    }
    public static void main(String[] args) {
        int V = 4;
        int[][] pre = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        // Step 3: Check whether a cycle exists
        boolean[] vis = new boolean[V];
        boolean[] recPath = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (isCycleDFS(i, vis, recPath, pre)) {
                    System.out.println("Cycle detected. No valid course order.");
                    return;
                }
            }
        }

        // Step 4: Find the valid course order
        boolean[] visi = new boolean[V];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < V; i++) {
            if (!visi[i]) {
                toLo(pre, visi, i, st);
            }
        }
        // Step 5: Pop the stack to print the order
        System.out.print("Course order: ");

        while (!st.isEmpty()) {
            System.out.print(st.pop() + " ");
        }
    }
}