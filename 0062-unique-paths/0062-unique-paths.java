class Solution {
    Integer[][] dp;
    public int uniquePaths(int m, int n) {
        // m = obstacleGrid.length;
        // n = obstacleGrid[0].length;
        // if(obstacleGrid[0][0] == 1 || obstacleGrid[m-1][n-1] == 1)
        //     return 0;
        dp = new Integer[m][n];

        return solve(0,0,m,n);
    }

    public int solve(int i,int j,int m,int n){
        if(i==m || j==n)
            return 0;
        if(dp[i][j] != null)
            return dp[i][j];
        if(i== m-1 && j==n-1)
            return 1;
        // if(grid[i][j] == 1)
        //     return 0;
        return dp[i][j] = solve(i+1,j,m,n)+solve(i,j+1,m,n);
    }
}