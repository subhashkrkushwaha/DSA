package Graphs;

import java.util.ArrayList;


// Unconditional direction and Unconditional weight
public class GraphBasic {
    static class Edge{
          int start;
          int destination;
          public Edge(int start,int destination){
              this.start=start;
              this.destination=destination;
          }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i]= new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0,1));

        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,3));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,1));
        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,2));
    }
    public static void main(String args[]){
        int V = 4;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        // Print 2's neighbour // single vartex neighobur print
//        for(int i=0;i<graph[2].size();i++){
//            Edge e = graph[2].get(i);
//            System.out.print(e.destination+ " ");
//        }
        // all element vertex
        for(int v =0;v<graph.length;v++){
            System.out.println();
            System.out.print("Neighbour of "+v+": ");
            for(int i=0;i<graph[v].size();i++){{
                   Edge e = graph[v].get(i);
                System.out.print(e.destination+" ");
                 }
            }
        }
    }
}
