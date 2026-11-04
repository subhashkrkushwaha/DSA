package Graphs;

public class Islands {
    int count = 0;

    public  void numIslands(int [][] grid, int i, int j,boolean[][] visited) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != 1 || visited[i][j]) {
            return ;
        }
        visited[i][j] = true;
        numIslands(grid, i - 1, j, visited);//top
        numIslands(grid, i + 1, j, visited);//bottom
        numIslands(grid, i , j-1, visited);//left
        numIslands(grid, i , j+1, visited);//right
    }
    static void main() {
        int[][] grid = {{1, 1, 1, 1, 0}, {1, 1, 0, 1, 0}, {1, 1, 0, 0, 0}, {0, 0, 0, 0, 0} };
        int row = grid.length;
        int col = grid[0].length;
        boolean[][] visited = new boolean[row][col];
        Islands is = new Islands();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (!visited[i][j] && grid[i][j] == 1) {
                    is.numIslands(grid,i,j,visited);// component visit
                    is.count++;
                }
            }
        }
        System.out.println("Number of Island : "+is.count);
    }
}
