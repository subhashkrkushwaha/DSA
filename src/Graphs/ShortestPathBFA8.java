package Graphs;

import java.util.ArrayList;

//Bellman ford  Algorithm
public class ShortestPathBFA8 {
    static class Edge{
        int st;
        int dis;
        int weight;
        public Edge(int st,int dis,int weight){
            this.st = st;
            this.dis = dis;
            this.weight = weight;
        }
    }
    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0,1,2));
        graph[0].add(new Edge(0,2,4));

        graph[1].add(new Edge(1,2,-4));

        graph[2].add(new Edge(2,3,2));

        graph[3].add(new Edge(3,4,4));

        graph[4].add(new Edge(4,1,-1));
    }

    // using bfs and time complexity is O(E + E long V)
    public static void bellmanFord(ArrayList<Edge>[] graph,int src,int V){
        int[] dis= new int[V];
        boolean[] vis = new boolean[V];
        for(int i=0;i<V;i++){
            if(i != src){
                dis[i]= Integer.MAX_VALUE;
            }
        }
         for(int k=0;k<V-1;k++){ // O(V)
             // O ( E)
             for(int i=0;i<V;i++){
                 for(int j=0;j<graph[i].size();j++){
                     Edge e = graph[i].get(j);
                       int u = e.st;
                       int v = e.dis;
                       if(dis[u] != Integer.MAX_VALUE &&  dis[u]+e.weight < dis[v]){
                           dis[v]=dis[u]+e.weight;
                       }
                 }
             }
         }
         for(int i=0;i<dis.length;i++){
             System.out.print(dis[i]+" ");
         }
    }
    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        bellmanFord(graph,0,V);
    }
}
