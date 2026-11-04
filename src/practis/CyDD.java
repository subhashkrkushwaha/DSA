package practis;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CyDD {
    static class Edge {
        int start;
        int destination;
        public Edge(int start, int destination){
            this.start = start;
            this.destination = destination;
        }
    }
    static class Pair{
        int x;
        int p;
        public Pair(int x, int p){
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

      public static boolean bfs(ArrayList<Edge>[] graph,boolean[] vis,int pra){
        if(graph == null){return false;}
        Queue<Pair>  q =new  LinkedList<>();
          q.add(new Pair(pra,-1));
          vis[pra]=true;
          boolean cycleFound = false;
          while(!q.isEmpty()){
            Pair current = q.remove();
            int node = current.x;
            int parent = current.p;
//                System.out.print(curr + " ");
                for(int i=0;i<graph[node].size();i++){
                    Edge e = graph[node].get(i);
                    int neighbour = e.destination;
                      if(!vis[neighbour]) {
                          vis[neighbour]=true;
                          q.add(new Pair(e.destination,node));
                      }else if( neighbour != parent){           // BackEdge
                          cycleFound = true;
                      }
                }
        }
        return  cycleFound ;
  }
    public static boolean dfs(ArrayList<Edge>[] graph,boolean[] vis,int pre){
        if(graph == null){return false;}
        System.out.print(pre+" ");
        vis[pre]=true;
        for(int i=0;i<graph[pre].size();i++){
            Edge e = graph[pre].get(i);
            if(vis[e.destination]==false){
                vis[i]=true;
                if(dfs(graph,vis,e.destination)){
                    return true;
                }
            }else if (vis[e.destination]==true && pre != e.destination){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] arg){
        int V = 7;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        boolean [] vis = new boolean[V];
//        System.out.print(dfs(graph,vis,0));
        for(int i=0;i<V;i++)
        {
            if(vis[i]==false){
                System.out.println(bfs(graph,vis,i));
//                System.out.print(dfs(graph,vis,i));
            }
        }
//        System.out.print(dfs(graph,vis,0));
    }
}
