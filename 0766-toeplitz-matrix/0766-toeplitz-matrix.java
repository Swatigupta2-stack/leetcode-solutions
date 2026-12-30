class Solution {
    public boolean isToeplitzMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        if(rows==1 || cols ==1) return true;
         
         int r=0,c=0;

        for(int i =0; i<cols; i++){
             r =0;
             c =i;
            int ele = matrix[r][c];
            
            while(r<rows && c<cols){
             
             if(matrix[r][c]!=ele) return false;
              r++;
              c++;
            }
        }
        for(int i=1; i<rows; i++){
            r=i;
            c=0;
            int e = matrix[r][c];
            while(r<rows && c<cols){
                if(matrix[r][c] != e) return false;
                r++;
                c++;
            }
        }
        return true;
    }
}