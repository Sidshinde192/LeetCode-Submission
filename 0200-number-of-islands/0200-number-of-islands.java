class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int count =0;
        int [][] visited = new int[n][m];

        int [] dr = {-1, 0, 1, 0};
        int [] dc = {0, 1, 0 , -1};


        for(int i =0; i< n;i++){
            for(int j = 0; j< m;j++){
                if(grid[i][j] == '1' && visited[i][j] == 0){
                    dfs(i, j, grid, visited, n, m, dr, dc);
                    count++;
                }
            }
        }

        return count;

    }

    public void dfs(int row, int col, char[][] grid, int [][] visited, int n, int m, int [] dr, int [] dc){
        visited[row][col] = 1;

        for(int i =0; i<4;i++){
            int nrow = row + dr[i];
            int ncol = col + dc[i];

            if(nrow >=0 && nrow<n && ncol >=0 && ncol <m && grid[nrow][ncol] == '1' && visited[nrow][ncol] == 0){
                dfs(nrow, ncol, grid, visited, n, m, dr, dc);
            }
        }
    }
}