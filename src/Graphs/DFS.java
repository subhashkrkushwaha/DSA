package Graphs;

import java.util.ArrayList;

public class DFS {
    static class Edge {
        int start;
        int destination;

        public Edge(int start, int destination) {
            this.start = start;
            this.destination = destination;
        }
    }
        public static void createGraph(ArrayList<Edge> graph[]) {
            for (int i = 0; i < graph.length; i++) {
                graph[i] = new ArrayList<Edge > ();
            }
            graph[0].add(new Edge(0, 1));
            graph[0].add(new Edge(0, 2));

            graph[1].add(new Edge(1, 0));
            graph[1].add(new Edge(1, 3));

            graph[2].add(new Edge(2, 0));
            graph[2].add(new Edge(2, 4));

            graph[3].add(new Edge(3, 1));
            graph[3].add(new Edge(3, 4));
            graph[3].add(new Edge(3, 5));

            graph[4].add(new Edge(4, 2));
            graph[4].add(new Edge(4, 3));
            graph[4].add(new Edge(4, 5));

            graph[5].add(new Edge(5, 3));
            graph[5].add(new Edge(5, 4));
            graph[5].add(new Edge(5, 6));
        }

 public static  void dfs(ArrayList<Edge> graph[],int  curr, boolean[] vis){
     System.out.print(curr+" ");
     vis[curr]=true;
     for(int i=0;i < graph[curr].size();i++){
         Edge e = graph[curr].get(i);
         if(vis[e.destination] == false){
             dfs(graph,e.destination,vis);
         }
     }
 }

    public static void main(String[] args) {
        int V=7;
        ArrayList<Edge>[] graph = new ArrayList[V];
        boolean[] vis=new boolean[V];// diconnected components
        createGraph(graph);
        for(int i=0;i<V;i++){
          if(vis[i] == false){
              dfs(graph,i,vis);
          }
        }

//        for(int i=0;i<graph[3].size();i++){
//            Edge e = graph[3].get(i);
//            System.out.print(e.destination+" ");
//        }
    }
}
