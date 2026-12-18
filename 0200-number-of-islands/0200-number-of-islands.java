class Solution {
    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int count =0;
         boolean[][] visited = new boolean[row][col];

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
            if(grid[i][j]=='1'){
            count++;
            dfs(i, j, grid);
            
            }
        }
        }
        return count;
    }

    void dfs(int nr, int nc, char[][] grid){
        int row = grid.length;
        int col = grid[0].length;
            if (nr < 0 || nr >= row || nc < 0 || nc >= col || grid[nr][nc] != '1') return;
                
                grid [nr][nc]= '*';
                dfs(nr-1,nc,grid);
                dfs(nr+1,nc,grid);
                dfs(nr,nc-1,grid);
                dfs(nr,nc+1,grid);
              

      }
    
}