class Solution {
    Integer[][] dp;
    int m;
    int n;
    public int maximalSquare(char[][] matrix) {
        m = matrix.length;
        n = matrix[0].length;
        dp = new Integer[m][n];
        int maxSide =0;
        for(int i=0;i<m;i++){
             for(int j=0;j<n;j++){
                maxSide = Math.max(maxSide,solve(i,j,matrix));
             }
        }
        return maxSide*maxSide;
    }
    public int solve(int i,int j, char[][] matrix){
        if(i<0 || j<0)
            return 0;
        if(dp[i][j] != null)
            return dp[i][j];
        if(matrix[i][j] == '0')
            return dp[i][j] = 0;
        int left = solve(i,j-1,matrix);
        int top = solve(i-1,j,matrix);
        int dia = solve(i-1,j-1,matrix);
        dp[i][j] = Math.min(Math.min(left,top),dia) + 1;
        return dp[i][j];
    }
}