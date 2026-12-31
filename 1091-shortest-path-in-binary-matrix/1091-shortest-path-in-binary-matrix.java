class Solution {
    class Pair{
        int r;
        int c;
        int d;

        Pair(int r, int c, int d){
            this.r = r;
            this.c = c;
            this.d = d;
        }
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
       

        if(grid[0][0] == 1 || grid[n-1][n-1] == 1){
            return -1;
        }
        int [][] dir = {
            {-1,-1}, {-1,0},{-1, 1},
            {0, -1}, {0, 1},
            {1, -1}, {1, 0}, {1,1}
        };

        boolean [][] visited = new boolean[n][n];
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, 0, 1));
        visited[0][0] = true;

        while(!q.isEmpty()){
            Pair curr = q.poll();
            int row = curr.r;
            int col = curr.c;
            int dis = curr.d;

            if(row == n-1 && col == n-1){
                return dis;
            }

            for(int [] dirs : dir){
                int nrow = row + dirs[0];
                int ncol = col + dirs[1];

                if(nrow >=0 && nrow<n&&ncol >=0 && ncol <n && !visited[nrow][ncol] && grid[nrow][ncol] == 0){
                    visited[nrow][ncol] = true;
                    q.add(new Pair(nrow, ncol, dis+1));
                }
            }
        }

        return -1;
        
    }
}