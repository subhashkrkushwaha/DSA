package practis;

import Graphs.CycleDetectionDG4;

import java.util.ArrayList;

public class CycleDetectionDGDD {

    static class Edge{
        int src;
        int des;
        public Edge(int src,int des){
            this.src= src;
            this.des = des;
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
    // usig DFS
    public static boolean detectCycle(ArrayList<Edge>[] graph,boolean[] vis,int start,boolean[] stack){

        vis[start] = true;
        stack[start]=true;
        for(int i=0;i<graph[start].size();i++){
             Edge e = graph[start].get(i);
             if(!vis[e.des]){
                 if(detectCycle(graph,vis,e.des,stack)){
                     return true;
                 }
             }else if(stack[e.des]){
                 return true;
             }
        }
        stack[start]=false;
        return false;
    }
    static void main(String[] args){
        int V=4;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        boolean[] vis=new boolean[V];
        boolean[] stack=new boolean[V];
        for(int i=0;i<V;i++){
            if(!vis[i]){
                System.out.print(detectCycle(graph,vis,i,stack));
            }
        }
    }
}
