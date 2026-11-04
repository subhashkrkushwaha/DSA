package Graphs;

import java.util.LinkedList;
import java.util.Queue;

// Multi source bfs
public class OrangesRotting {

    static class Pair{
        int i;
        int j;
        int t;
        Pair(int i,int j,int t){
            this.i=i;
            this.j=j;
            this.t = t;
        }
    }
    static void main(String[] args) {
        int[][]  grid = {{2,1,1},{1,1,0},{0,1,1}};
        int row=grid.length;
        int col = grid[0].length;
        boolean[][] vis=new boolean[row][col];
        Queue<Pair> q=new LinkedList<>();// Pair i,j,time
        // push all sources in queue
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j,0));
                    vis[i][j] = true;
                }
            }
        }
        int ans=0;
        while(!q.isEmpty()){
            Pair  p=q.remove();
            int i=p.i;
            int j=p.j;
            int t=p.t;
            ans=Math.max(ans,t);
            if(i-1 >=0 && !vis[i-1][j] && grid[i-1][j]==1){ //top
                q.add(new Pair(i-1,j,t+1));
                vis[i-1][j]=true;
            }
            if(i+1 < row && !vis[i+1][j] && grid[i+1][j]==1){ //bottom
                q.add(new Pair(i+1,j,t+1));
                vis[i+1][j]=true;
            }if(j-1 >=0 && !vis[i][j-1] && grid[i][j-1]==1){ //left
                q.add(new Pair(i,j-1,t+1));
                vis[i][j-1]=true;
            }if(j+1 < col && !vis[i][j+1] && grid[i][j+1]==1){ //right
                q.add(new Pair(i,j+1,t+1));
                vis[i][j+1]=true;
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j] == 1 && !vis[i][j]){
                   ans = -1;
                }
            }
        }
        System.out.println("The minimum number of minutes : "+ans);
    }
}
