package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CycleDetectionUnG5 {
    static class Edge{
        int src;
        int dis;
        public Edge(int src,int dis){
            this.src= src;
            this.dis = dis;
        }
    }

    static class Parents {
        Integer x;
        int p;
        public Parents(Integer x, int p){
            this.x = x;
            this.p = p;
        }
    }
    public static  void createGraph(ArrayList<Edge>[] graph){
        for (int i=0;i< graph.length;i++){
            graph[i]= new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,4));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,2));
//        graph[1].add(new Edge(1,4));  // disconnect direction

        graph[2].add(new Edge(2,1));
        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,2));

        graph[4].add(new Edge(4,0));
//        graph[4].add(new Edge(4,1));           // disconnect direction
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,4));
    }
    // Time complexity O(V + E)
    public static boolean unDfsUndGraS(ArrayList<Edge>[] graph,int crr,boolean[] vis,int par){
        vis[crr]=true;
        for(int i=0;i<graph[crr].size();i++){
            Edge e = graph[crr].get(i);
               if(vis[e.dis] == true && par != e.dis){              // case 1
                   return true;
               }
               if(!vis[e.dis] ) {                                  // case 2

                 if(  unDfsUndGraS(graph,e.dis,vis,crr)){           // case 3
                     return true;
                 }
               }
        }
        return false;
    }

    public static boolean detectCycleUn(
            ArrayList<Edge>[] graph, int curr, boolean[] vis, int pre) {
        if (graph == null || graph.length == 0) {
            return false;
        }
        Queue<Parents> q = new LinkedList<>();
        vis[curr] = true;  // Mark the starting node visited
        q.add(new Parents(curr, pre));
        while (!q.isEmpty()) {
            Parents current = q.remove();
            int node = current.x;
            int parent = current.p;
            // Traverse neighbours of the current node
            for (int i = 0; i < graph[node].size(); i++) {
                Edge e = graph[node].get(i);
                int neighbour = e.dis;
                if (!vis[neighbour]) {
                    vis[neighbour] = true;
                    q.add(new Parents(neighbour, node));
                } else if (neighbour != parent) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args){
        int V=6;
        int prants=0;
      ArrayList<Edge>[] graph = new ArrayList[V];
      createGraph(graph);
        System.out.println(unDfsUndGraS(graph,0, new boolean[V],prants));
//                boolean[] vis = new boolean[V];
//                int pre=0;
//                System.out.println(detectCycleUn(graph,0, vis, pre));
    }
}
