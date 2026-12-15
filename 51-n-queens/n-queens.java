class Solution {
    List<List<String>> ans = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];
        for(char[] row : board){
            Arrays.fill(row,'.');
        }
        backtrack(board,0);
        return ans;
    }
    public void backtrack(char[][] board, int row){
        if(row==board.length) {
            List<String> temp = new ArrayList<>();
            for(int i=0;i<board.length;i++){
                String st = "";
                for(int j=0;j<board.length;j++){
                    st += board[i][j];
                }
                temp.add(st);
            }
            ans.add(temp);
            return;
        }

        for(int j=0;j<board.length;j++){
            if(isSafe(board,row,j)){
                board[row][j] = 'Q';
                backtrack(board,row+1);
                board[row][j] = '.';
            }
        }
    }
    public boolean isSafe(char[][] board, int row, int col){
        for(int i = row-1; i>=0; i--){
            if(board[i][col]=='Q') return false;
        }

        for(int i = row-1, j=col-1; i>=0 && j>=0; i--, j--){
            if(board[i][j]=='Q') return false;
        }
        for(int i = row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j]=='Q') return false;
        }
        return true;
    }
}