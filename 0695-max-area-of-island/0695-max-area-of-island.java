class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int count =0;
        int [][] visited = new int[n][m];
        int[] dr= {-1,0,1,0};
        int [] dc= {0,1,0,-1};
         int maxArea = 0;
        for(int i =0; i< n;i++){
            for(int j =0; j< m;j++){
                if(grid[i][j] == 1 && visited[i][j] == 0){
                   int currentArea =
                        dfs(i, j, n, m, grid, visited, dr, dc);

                    maxArea = Math.max(maxArea, currentArea);
                }
            }
        }

        return maxArea;
    }

    public int  dfs(int row, int col, int n, int m, int[][] grid, int[][] visited, int[] dr, int[] dc){
        visited[row][col] = 1;
        int area = 1;

        for(int i =0; i< 4;i++){
            int nrow = dr[i] + row;
            int ncol = dc[i] + col;

            if(nrow >=0 && nrow < n && ncol >= 0 && ncol < m && visited[nrow][ncol] == 0 && grid[nrow][ncol] == 1){
                area += dfs(nrow, ncol, n, m, grid, visited, dr, dc);
            }
        }

         return area;
    }
}