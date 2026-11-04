package practis;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EGBWD {

         static class Edge{
             int start;
             int destination;
             int weight;
             public Edge(int start,int destination,int weight){
                 this.start=start;
                 this.destination=destination;
                 this.weight=weight;
             }
         }
         public static void createGraph(ArrayList<Edge> graph[]){
             for(int i =0;i<graph.length;i++){
                 graph[i]=new ArrayList<Edge>();
             }
             graph[0].add(new Edge(0,2,2));

             graph[1].add(new Edge(1,2,10));
             graph[1].add(new Edge(1,3,0));

             graph[3].add(new Edge(3,2,-1));
         }

    public static void main(String[] args){
          int V=4;
          ArrayList<Edge>[] graph= new ArrayList[V];
          createGraph(graph);
          ArrayList<Edge> allW= new ArrayList<>();
          for(int i=0;i<graph.length;i++){
              allW.addAll(graph[i]);
          }
          Collections.sort(allW, Comparator.comparingInt(e-> e.weight));
        System.out.println("Edges sorted by weight:");
          for(Edge e : allW){
              System.out.println(e.start+"->"+e.destination+"->"+e.weight+" ");
          }
    }
}
