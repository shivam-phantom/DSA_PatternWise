class Solution {
    int m;
    int n;
    Boolean[][] dp;
    public boolean isInterleave(String s1, String s2, String s3) {
        m = s1.length();
        n = s2.length();
        if(m+n != s3.length())
            return false;
        dp = new Boolean[m+1][n+1];
        return solve(0,0,s1,s2,s3);
    }
    public boolean solve(int i,int j,String s1, String s2, String s3){
        if(i==m && j==n)
            return true;
        if(dp[i][j] != null)
            return dp[i][j];
        int k = i+j;
        boolean task1 = false;
        boolean task2 = false;
        // if(s1.charAt(i)==s3.charAt(k) && s2.charAt(j)==s3.charAt(k))
        //     dp[i][j] = solve(i+1,j,k+1,s1,s2,s3) || solve(i,j+1,k+1,s1,s2,s3);
        if(i<m && s1.charAt(i)==s3.charAt(k))
            task1 = solve(i+1,j,s1,s2,s3);
        if(j<n && s2.charAt(j)==s3.charAt(k))
            task2 = solve(i,j+1,s1,s2,s3);
        // else
        //     return dp[i][j] = false;
        return dp[i][j] = task1 || task2;
    }
}