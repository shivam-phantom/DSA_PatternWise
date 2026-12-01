class Solution {
    public int minimumDeleteSum(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        // if(m==0 || n==0)
        //     return Math.max(m,n);
        if(word1.equals(word2))
            return 0;
        
        int dp[][] = new int[m+1][n+1];
        for(int i=1;i<=m;i++)
            dp[i][0] = dp[i-1][0] + word1.charAt(i-1);
        for(int i=1;i<=n;i++)
            dp[0][i] = dp[0][i-1] + word2.charAt(i-1);
        int sum =0;
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                } else{
                    int insert = dp[i][j-1] + word2.charAt(j-1);
                    int delete = dp[i-1][j] + word1.charAt(i-1);
                    // int replace = dp[i-1][j-1] +1;
                    // dp[i][j] = Math.min(Math.min(insert,delete),replace);
                    dp[i][j] = Math.min(insert,delete);
                    // sum += insert>delete?word2.charAt(j-1):word1.charAt(i-1);
                }
            }
        }
        return dp[m][n];
    }
}