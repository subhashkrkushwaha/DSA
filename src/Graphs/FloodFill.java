package Graphs;

public class FloodFill {

    public static int[][] floodFill(int[][] image, int i, int j, int color,boolean[][] vis) {

         if(i < 0 || i>= image.length || j< 0 || j>= image[0].length || image[i][j] != 1 || vis[i][j]){
             return image;
         }
         vis[i][j] = true;
         image[i][j] = color;
         if( i-1 >= 0 && i < image.length-1  && j >= 0 && j < image[0].length-1 && image[i-1][j] == 1 && !vis[i-1][j]){ // top
             floodFill(image, i-1, j, color, vis);
         }
        if( i+1 >= 0 && i < image.length-1  && j >= 0 && j < image[0].length-1 && image[i+1][j] == 1 && !vis[i+1][j]){ // bottom
            floodFill(image, i+1, j, color, vis);
        }
        if( i >= 0 && i < image.length-1  && j-1 >= 0 && j < image[0].length-1 && image[i][j-1] == 1 && !vis[i][j-1]){ // left
            floodFill(image, i, j-1, color, vis);
        }
        if( i >= 0 && i < image.length-1  && j+1 >= 0 && j < image[0].length-1 && image[i][j+1] == 1 && !vis[i][j+1]){ // right
            floodFill(image, i, j+1, color, vis);
        }
        return image;
    }

    static void main(String[] args) {
       int[][] image = {{1,1,1},{1,1,0},{1,0,1}};int sr = 1, sc = 1, color = 2;
        boolean[][] visited = new boolean[image.length][image[0].length];
        System.out.println(floodFill(image, sr, sc, color,visited));
        for(int i = 0; i < image.length; i++){
            System.out.println();
            for(int j = 0; j < image[0].length; j++){
                System.out.print(image[i][j]+" ");
            }
        }
    }
}
