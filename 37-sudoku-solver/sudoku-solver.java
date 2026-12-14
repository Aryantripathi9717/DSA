class Solution {
    public void solveSudoku(char[][] board) {
        solveSudoku(board,0,0);
    }

    public boolean solveSudoku(char[][] board, int row, int col){
        if(row==9) return true;

        int nextRow = row, nextCol = col+1;
        if(col==8){
            nextRow = row + 1;
            nextCol = 0;
        }
        if(board[row][col]!='.') return solveSudoku(board,nextRow, nextCol);

        for(int digit = 1; digit < 10 ; digit++){
            if(isSafe(board,row,col,digit)){
                board[row][col] = (char) (digit + '0');
                if(solveSudoku(board,nextRow,nextCol)) return true;
                board[row][col] = '.';
            }
        }
        return false;
    }
    public boolean isSafe(char[][] board, int row, int col, int digit){
        char ch =  (char) (digit + '0');
        for(int i=0;i<9;i++) if(board[i][col]==ch) return false;
        for(int j=0;j<9;j++) if(board[row][j]==ch) return false;

        int sr = (row/3)*3;
        int sc = (col/3)*3;
        for(int i=sr;i<sr+3;i++){
            for(int j=sc;j<sc+3;j++){
                if(board[i][j]==ch) return false;
            }
        }
        return true;
    }
}