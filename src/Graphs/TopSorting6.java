package Graphs;

import java.util.ArrayList;
import java.util.Stack;

//
//Topological Sorting apply only Directed Acyclic Graph
//Linear ordering of vertices/node  such that for every directed edge U -> V , vertex u comes before v in the order.
// IN topological Sorting we don't need that fixed answer we have possible answer
// IN Graph we use topological Sorting for dependency base problem
public class TopSorting6 {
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
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }
    public static void topSortingUtil(ArrayList<Edge>[] graph, int curr, boolean[] vis, Stack<Integer> stack ){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dis]){
                topSortingUtil(graph,e.dis,vis,stack);
            }
        }
        stack.push(curr);
    }
public static void toSort(ArrayList<Edge>[] graph,int V){
        boolean[] vis= new boolean[V];
        Stack<Integer> stack = new Stack<>();
        for(int i =0;i<V;i++){
            if(!vis[i]){
                topSortingUtil(graph,i,vis,stack);
            }
        }
        while (!stack.isEmpty()){
            System.out.print(stack.pop()+" ");
        }
}
    public static void main(String[] args) {
        int V=6;
        ArrayList<Edge>[] graph = new ArrayList[V];
//        boolean[] vis=new boolean[V];// diconnected components
//        Stack<Integer> s = new Stack<>();
        createGraph(graph);
        toSort(graph,V);
/*        for(int i=0;i<V;i++){
          if(!vis[i]){
            topSortingUtil(graph,i,vis,s);
          }
        }*/
    }
}
