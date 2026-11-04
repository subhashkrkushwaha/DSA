package practis;
import Graphs.BFS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GBD {


     static class Edge {
          int start;
          int destination;
          public Edge(int start, int destination){
               this.start = start;
               this.destination = destination;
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
     public static void createGraph(ArrayList<Edge> graph[]){
          for(int i =0;i<graph.length;i++){
               graph[i] = new ArrayList<Edge>();
          }
          graph[0].add(new Edge(0,1));
          graph[0].add(new Edge(0,2));

          graph[1].add(new Edge(1,0));
          graph[1].add(new Edge(1,3));

          graph[2].add(new Edge(2,0));
          graph[2].add(new Edge(2,4));

          graph[3].add(new Edge(3,1));
          graph[3].add(new Edge(3,4));
          graph[3].add(new Edge(3,5));

          graph[4].add(new Edge(4,2));
          graph[4].add(new Edge(4,3));
          graph[4].add(new Edge(4,5));

          graph[5].add(new Edge(5,3));
          graph[5].add(new Edge(5,4));
          graph[5].add(new Edge(5,6));
     }


//     //using dfs
     public static boolean detectCycleUn(ArrayList<Edge> graph[],int curr,boolean vis[],int pre){
          vis[curr]=true;
          for(int i=0;i<graph[curr].size();i++){
               Edge e = graph[curr].get(i);
                if(!vis[e.destination]){
                     vis[i]=true;
                     if(detectCycleUn(graph,e.destination, vis,curr)){
                          return true;
                     }
                }else if(vis[e.destination] == true &&  pre != e.destination){
                     return  true;
                }
          }
          return  false;
     }
     //using bfs if we meet back edge condition then we know that cycle is exits

     public static boolean detectCycleUnBfs(ArrayList<Edge> graph[], int curr, boolean[] vis, int pre) {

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
                    int neighbour = e.destination;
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
          int V = 7;
          ArrayList<Edge>[] graph = new ArrayList[V];
          createGraph(graph);
           boolean[] vis = new boolean[V];
          int pre=0;
//          System.out.println(detectCycleUn(graph,0, vis, pre));
          System.out.println(detectCycleUnBfs(graph,0, vis, -1));


     }
}
