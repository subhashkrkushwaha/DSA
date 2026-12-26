package Graphs;

import java.util.ArrayList;

//All paths from source to target
//for give src and tar print all paths that exist from src to tar
public class AllPath3 {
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
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));
    }
    // O(V^V)
    public static void allPath(ArrayList<Edge>[] graph,boolean[] vis,int curr,String path,int target){
        if(curr == target){
            System.out.println(path);
            return;
        }
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dis] ){
                vis[curr]=true;
                allPath(graph,vis,e.dis,path+e.dis,target);
                vis[curr]=false; // backtracking
            }
        }
    }
    public static void main(String[] args) {
        int V=7;
        ArrayList<Edge>[] graph = new ArrayList[V];
        boolean[] vis=new boolean[V];// diconnected components
        createGraph(graph);
        int start=0,tar=5;
        allPath(graph,vis,start,"0",tar);
    }
}
