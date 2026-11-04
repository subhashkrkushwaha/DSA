package Graphs;

import java.util.ArrayList;
import java.util.*;

//Dijkstra's Algorithm             Apply only positive weighted graph And using BFS, We don't use normal queue that place use PriorityQueue
// Shortest path from src to all vertices for weighted graph.
public class ShortestPathS7 {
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

        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,7));

        graph[2].add(new Edge(2,4,3));

        graph[3].add(new Edge(3,5,1));

        graph[4].add(new Edge(4,3,2));
        graph[4].add(new Edge(4,5,5));
}
 public static class Pair implements Comparable<Pair>{
           int node;
           int dist;
            Pair(int n,int d){
            this.node = n;
            this.dist = d;
        }
        @Override
        public int compareTo(Pair p2){
            return this.dist - p2.dist;           // ascending order
//            return  p2.dist - this.dist;        // descending order
        }
    }
    // using bfs and time complexity is O(E + E long V)
public static void dijkstra(ArrayList<Edge>[] graph,int src,int V){
        boolean[] vis = new boolean[V];
        int[] dis = new int[V];
        for(int i=0;i<V;i++){
            if(i != src){
                dis[i]=Integer.MAX_VALUE;
            }
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src,0));
        //bfs
            while(!pq.isEmpty()){
                Pair curr = pq.remove(); // shortest
                if(!vis[curr.node]){
                  vis[curr.node]= true;
                  for(int i=0;i<graph[curr.node].size();i++){
                      Edge e = graph[curr.node].get(i);
                      int u = e.st;
                      int v = e.dis;
                      if(dis[u] + e.weight < dis[v]){
                          dis[v]=dis[u]+e.weight;
                          pq.add(new Pair(v,dis[v]));
                      }
                  }
                }
            }
     for(int i=0;i<V;i++){
         System.out.print(dis[i]+" ");
     }
}
    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        dijkstra(graph,0,V);

    }
}
