package Graphs;

import java.util.ArrayList;

public class CycleDetectionDG4 {

    static class Edge{
        int src;
        int dis;
        public Edge(int src,int dis){
            this.src= src;
            this.dis = dis;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i< graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 0));
    }
    public static boolean dfsCycleDetection(ArrayList<Edge>[] graph,boolean vis[],int curr,boolean stack[]  ){
        vis[curr]=true;
        stack[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(stack[e.dis]){//cycle  edge back
                return true;
            } else   if(!vis[e.dis]){
                if(dfsCycleDetection(graph,vis,e.dis,stack)){
                    return true;
                }
            }
        }
        stack[curr]=false;
        return false;
    }
    public static void main(String[] args) {
        int V=4;
        ArrayList<Edge>[] graph = new ArrayList[V];
        boolean[] vis=new boolean[V];// diconnected components
        boolean[] stack=new boolean[V];
        createGraph(graph);
        for(int i=0;i<V;i++){
            if(!vis[i]){
           boolean cycle = dfsCycleDetection(graph,vis,0,stack);
           if(cycle){
               System.out.println(cycle);
               break;
           }
            }
        }
    }
}
