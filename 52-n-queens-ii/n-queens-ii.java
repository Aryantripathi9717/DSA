class Solution {
    int ans = 0;
    public int totalNQueens(int n) {
        char board[][] = new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='X';
            }
        }
        backtrack(board, 0);
        return ans;
    }
    void backtrack(char[][] board, int row){
        if(row==board.length){
            ans++;
            return;
        }
        for(int j=0;j<board.length;j++){
            if(isSafe(board, row, j)){
                board[row][j] = 'Q';
                backtrack(board, row+1);
                board[row][j] = 'X';
            }
        }
    }
    boolean isSafe(char[][] board, int row, int col){

        for(int i=row-1; i>=0; i--){
            if(board[i][col]=='Q') return false;
        }

        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
            if(board[i][j]=='Q') return false;
        }
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j]=='Q') return false;
        }

        return true;
        
    }
}