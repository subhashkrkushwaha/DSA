package Graphs;
import java.util.*;

//Minimum Spanning Tree // using prim's Algorithm
public class MinimumSpanningT9 {
    static class Edge{
        int sr;
        int dis;
        int weight;
        public Edge(int s,int d,int w){
            this.sr = s;
            this.dis = d;
            this.weight = w;
        }
    }
    public static void createGraph(ArrayList<Edge>[] graph){
          for(int i =0;i<graph.length;i++){
              graph[i]=new ArrayList<>();
          }
          graph[0].add(new Edge(0,1,10));
          graph[0].add(new Edge(0,2,15));
          graph[0].add(new Edge(0,3,30));

          graph[1].add(new Edge(1,0,10));
          graph[1].add(new Edge(1,3,40));

          graph[2].add(new Edge(2,0,15));
          graph[2].add(new Edge(2,3,50));

          graph[3].add(new Edge(3,1,40));
          graph[3].add(new Edge(3,0,30));
          graph[3].add(new Edge(3,2,50));
    }
    static class Pair implements Comparable<Pair>{
        int node;
        int cost;
        public Pair(int n, int c){
            this.node= n;
            this.cost = c;
        }
        @Override
      public   int compareTo(Pair p2){
            return this.cost- p2.cost;
        }
    }
    //time complexity E log E
    public static  void primsAlgo(ArrayList<Edge>[] graph,int src,int V){
        PriorityQueue<Pair> pq = new PriorityQueue<>();//non mst
        boolean[] vis = new boolean[V];//mst
        pq.add(new Pair(src,src));
        int mstCost=0;
        while(!pq.isEmpty()){
            Pair curent = pq.remove();
            if(!vis[curent.node]){
                vis[curent.node]=true;
                mstCost += curent.cost;
                for(int i=0;i<graph[curent.node].size();i++){
                    Edge e = graph[curent.node].get(i);
                    if(!vis[e.dis]){
                        pq.add( new Pair(e.dis,e.weight));
                    }
                }
            }
        }
        System.out.println("Minimum cost of mst "+mstCost);
    }
    public static void main(String[] agrs){
        int V = 4;
        ArrayList<Edge>[] graph= new ArrayList[V];
        createGraph(graph);
        primsAlgo(graph,0,V);
    }
}
