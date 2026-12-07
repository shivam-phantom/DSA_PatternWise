class Solution {
    Integer[][] dp;
    int m;
    int n;
    public int longestIncreasingPath(int[][] matrix) {
        m = matrix.length;
        n = matrix[0].length;
        dp = new Integer[m][n];
        int maxLen =0;
        for(int i=0;i<m;i++){
             for(int j=0;j<n;j++){
                maxLen = Math.max(maxLen,solve(i,j,matrix));
             }
        }
        return maxLen;
    }
    public int solve(int i,int j, int[][] matrix){
        if(i<0 || j<0 || i>=m || j>=n)
            return 0;
        if(dp[i][j] != null)
            return dp[i][j];
        // if(matrix[i][j] >  )
        //     return dp[i][j] = 1;
        int val = matrix[i][j];
        int left = 0;
        int top = 0;
        int down = 0;
        int right =0;
        if(j>0 && matrix[i][j-1]>val){
            left = solve(i,j-1,matrix);
        }
        if(i>0 && matrix[i-1][j]>val){
            top = solve(i-1,j,matrix);
        }
        if(i<m-1 && matrix[i+1][j]>val){
            down = solve(i+1,j,matrix);
        }
        if(j<n-1 && matrix[i][j+1]>val){
            right = solve(i,j+1,matrix);
        }
        dp[i][j] = Math.max(Math.max(Math.max(left,right),top),down) + 1;
        return dp[i][j];
    }
}