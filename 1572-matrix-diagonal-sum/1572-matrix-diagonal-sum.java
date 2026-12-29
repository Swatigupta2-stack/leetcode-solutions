class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
       boolean[][] visited = new boolean[n][n];

       int psum = 0;
       int r=0,c=0;
       while(r<n){
        visited[r][c] = true;
        psum = psum + mat[r][c];
        r++;
        c++;

       }
       int ssum = 0;
       r = 0;
       c = n-1;
       while(r<n){
        if(!visited[r][c]){
            ssum = ssum + mat[r][c];
        }
        r++;
        c--;
       }
       return psum + ssum;

    }
}