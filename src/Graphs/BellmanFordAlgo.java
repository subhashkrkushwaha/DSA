package Graphs;

import java.util.ArrayList;
import java.util.Arrays;

// Bellman Ford Algorithm is Dynamic Algorithm/Programming
// Bellman Ford Algorithm not work on negative weight cycle because if we try do every loop go depper distance like -1 ... -10
public class BellmanFordAlgo {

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
        graph[1].add(new Edge(1,4,-1));

        graph[2].add(new Edge(2,3,2));

        graph[3].add(new Edge(3,4,4));

//        graph[4].add(new Edge(4,1,-1));
    }

    public static void bellmanFord(ArrayList<Edge>[] graph,int s,int v){
        int[] dis = new int[v];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[s]=0;
        for(int i=0;i<v-1;i++){ // we use v-1 because if we reach one to second point we need to v-1 step at final
            for(int u=0;u<v;u++){ // we imagine the graph like u ----> v
                for(Edge edge  : graph[u]){
                    int newW = dis[u] + edge.weight;
                    if( dis[edge.dis]>newW){
                        dis[edge.dis]=newW;
                    }
                }
            }
        }
            System.out.print(Arrays.toString(dis)+" ");
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        bellmanFord(graph,0,V);
    }
}
