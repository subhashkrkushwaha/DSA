package Graphs;
import java.util.ArrayList;
import java.util.Stack;

public class kossarajuAlgo11 {

    static class Edge{
        int st;
        int dist;
        public Edge(int s,int d){
            this.st = s;
            this.dist = d;
        }
    }
    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0,2));
        graph[0].add(new Edge(0,3));

        graph[1].add(new Edge(1,0));

        graph[2].add(new Edge(2,1));

        graph[3].add(new Edge(3,4));
    }
    public static void toSort(ArrayList<Edge>[] graph,int curr,boolean[] vis,Stack<Integer> st){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dist]){
           toSort(graph,e.dist,vis,st);
            }
        }
        st.push(curr);
    }
   public static void dfs(ArrayList<Edge>[] graph,int curr,boolean[] vis){
        vis[curr]=true;
        System.out.print(curr+" ");
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dist]){
                dfs(graph,e.dist,vis);
            }
        }
   }
    public static void kosarajuAlgo(ArrayList<Edge>[] graph,int V){
        //Step 1 O(V+E)
        Stack<Integer> st = new Stack<>();
        boolean[] vis = new boolean[V];
        for(int i=0;i<V;i++){
            if(!vis[i]){
              toSort(graph,i,vis,st);
            }
        }
        //step 2 O( V+E)
        ArrayList<Edge>[] tanpose= new ArrayList[V];
        for(int i=0;i<tanpose.length;i++){
            vis[i]=false;
            tanpose[i]=new ArrayList<Edge>();
        }
           for(int i=0;i<V;i++){
               for(int j =0;j<graph[i].size();j++){
                   Edge e = graph[i].get(j);//e.st-> e.dist all thing is reverse
                   tanpose[e.dist].add(new Edge (e.dist,e.st));
               }
           }
     // step 3 O(V+E)
        while(!st.isEmpty()){
            int curr = st.pop();
            if(!vis[curr]){
                dfs(tanpose,curr,vis);
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        int V=5;
        ArrayList<Edge>[] graph= new ArrayList[V];
        createGraph(graph);
        kosarajuAlgo(graph,V);
    }
}
