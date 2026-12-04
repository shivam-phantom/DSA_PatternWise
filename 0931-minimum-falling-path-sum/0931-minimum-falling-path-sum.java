class Solution {
    Integer[][] dp;
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        dp = new Integer[m][n];
        int min = Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
            min = Math.min(min, solve(0,i,matrix));
        return min;
    }

    public int solve(int i,int j,int[][] matrix){
        int m = matrix.length;
        int n = matrix[0].length;
        
        if(j>=n || j<0)
            return Integer.MAX_VALUE/2;
        
        if (i == matrix.length - 1)
            return matrix[i][j];
        
        if(dp[i][j]!=null && !(dp[i][j]>=Integer.MAX_VALUE/2))
            return dp[i][j];
        
        int down =solve(i+1,j,matrix);
        int lDia =solve(i+1,j-1,matrix);
        int rDia =solve(i+1,j+1,matrix);
        return dp[i][j] = matrix[i][j] + Math.min(Math.min(down,lDia),rDia);
    }
}