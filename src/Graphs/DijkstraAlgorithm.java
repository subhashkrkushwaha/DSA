package Graphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

//Dijkstra's Algorithm is Greedy Algorithm
public class DijkstraAlgorithm {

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

    //node = current vertex.
    //des = distance from source to that vertex.
      public static class Pair implements Comparable<Pair>{
         int curr;
         int des;
         Pair(int curr,int des){
             this.curr=curr;
             this.des=des;
         }
          @Override
          public int compareTo(Pair p) {
              return this.des-p.des;
          }
      }
    public static void dijkstra(ArrayList<Edge>[] graph,int src,int V){
        int[] dest = new int[V];
        Arrays.fill(dest,Integer.MAX_VALUE);
        dest[src]=0;
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        // destination value and edge value
        pq.add(new  Pair(src,0));
        while(!pq.isEmpty()){
            Pair p = pq.poll();
            // Ignore outdated entries
//            if (p.des > dest[p.curr]) {
//                continue;
//            }
            for(int i=0;i<graph[p.curr].size();i++){
                Edge e = graph[p.curr].get(i);

                //Edge relaxation
                int edg = dest[p.curr] + e.weight;
                if(  edg < dest[e.dis] ){
                    dest[e.dis]=edg;
                    pq.add(new Pair(e.dis,edg));
                }
            }
        }
        System.out.print(Arrays.toString(dest));
    }
   public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        dijkstra(graph,0,V);

    }
}
