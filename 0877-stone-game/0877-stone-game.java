class Solution {
    Integer[][] dp;
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        //it will store the difference betwenn Alice vs Bob score. Therefore, it it comes postitive Alice won.
        dp = new Integer[n][n];
        return solve(0,n-1,piles)>0;
    }
    public int solve(int i,int j,int[] piles){
        if(i == j)
            return piles[i];
        if(dp[i][j] !=null)
            return dp[i][j];
        int takeLeft = piles[i] - solve(i+1,j,piles);
        int takeRight = piles[j] - solve(i,j-1,piles);
        return dp[i][j] = Math.max(takeLeft,takeRight);
    }
}