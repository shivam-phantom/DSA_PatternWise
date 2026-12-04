class Solution {
    Integer[][] dp;
    int m;
    int n;
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        m = obstacleGrid.length;
        n = obstacleGrid[0].length;
        if(obstacleGrid[0][0] == 1 || obstacleGrid[m-1][n-1] == 1)
            return 0;
        dp = new Integer[m][n];

        return solve(0,0,obstacleGrid);
    }
    public int solve(int i,int j,int[][] grid){
        if(i==m || j==n)
            return 0;
        if(dp[i][j] != null)
            return dp[i][j];
        if(i== m-1 && j==n-1)
            return 1;
        if(grid[i][j] == 1)
            return 0;
        return dp[i][j] = solve(i+1,j,grid)+solve(i,j+1,grid);
    }
}