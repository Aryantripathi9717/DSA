class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        Integer[][] memory = new Integer[m][n];
        return totalWays(obstacleGrid,0,0,m,n,memory);
    }

    public int totalWays(int[][] obs, int row, int col , int m , int n, Integer[][] memory){
        if(row>=m || col>=n) return 0;
        if(obs[row][col]==1) return 0;
        if(row == m-1 && col== n-1) return 1;
        if(memory[row][col]!=null) return memory[row][col];

        int t1 = totalWays(obs,row+1,col,m,n,memory);
        int t2 = totalWays(obs,row,col+1,m,n,memory);
        memory[row][col] = t1+t2;
        return memory[row][col];
    }
}