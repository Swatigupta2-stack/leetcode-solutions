
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();

        char[][] board = new char[n][n];
        for(int i = 0; i < n; i++) {
      
      
      
            Arrays.fill(board[i], '.');//ith row ke har column ko . se bhar do,,, '.' means that cell is empty
        }

        solve(0, board, ans, n);

        return ans;
    }


    public void solve(int row, char[][] board,List<List<String>> ans, int n) {

        // Base case
        if(row == n) {//mtlb sare rows visit kar liye
            List<String> temp = new ArrayList<>();

            for(int i = 0; i < n; i++) {
             temp.add(new String(board[i]));//e.g. board[0] == ['.', 'Q', '.', '.'] to ise string me convrt krke temp me daal do
        }

            ans.add(temp);
            return;
        }

        // Tryng each n every column 
        for(int col = 0; col < n; col++) {

            if(isSafe(row, col, board, n)) {

                // if is is true,,that col is empty so keep Q there
                board[row][col] = 'Q';
    /// Move to next row
                solve(row + 1, board, ans, n);
                // Backtrack
                board[row][col] = '.';//incase that path doesn't lead to a valid solution.
                //here we are checking every path/way of putting Q so incase if we choose a path that leads to no solution that we should remove the Q(s) from those cells
            }
        }
    }

    public boolean isSafe(int row, int col, char[][] board, int n) {

        // Check upper column....column wise ek hi Q ho sakti hai
        for(int i = 0; i < row; i++) {
            if(board[i][col] == 'Q') return false;
        }

        // Check upper-left diagonal
        for(int i = row - 1, j = col - 1;i >= 0 && j >= 0; i--, j--) {//yess we can write for loop like this also
         //diagonal wise bhi ek hi Q ho sakti hai ek diagonal me
            if(board[i][j] == 'Q') return false;
        }
        // Check upper-right diagonal
        for(int i = row - 1, j = col + 1;i >= 0 && j < n; i--, j++) {

            if(board[i][j] == 'Q') return false;
        }

        return true;
    }
}
