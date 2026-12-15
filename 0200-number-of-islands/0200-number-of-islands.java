class Solution {
    public void dfs(char[][] grid, int r, int c){
        int m = grid.length;
        int n = grid[0].length;
        if(r<0 || c<0 || r>=m || c>=n || grid[r][c]=='0'){
            return;
        }

        grid[r][c]='0';

        // movement of four direction
        dfs(grid,r-1,c); // up
        dfs(grid,r+1,c); // down
        dfs(grid,r,c-1); // left
        dfs(grid,r,c+1); // right
    }
    public int numIslands(char[][] grid) {
        int count = 0;
        int m = grid.length;
        int n = grid[0].length;
        for(int i = 0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]=='1'){
                   count++;

                   dfs(grid,i,j);
                }
            }
        }
        return count;
    }
}