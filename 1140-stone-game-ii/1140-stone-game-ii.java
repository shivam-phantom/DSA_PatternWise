class Solution {
    int[][] dp;
    int[] suf;
    int n;
    public int stoneGameII(int[] piles) {
        n = piles.length;
        suf = new int[n+1];
        for(int i=n-1;i>=0;i--){
            suf[i]  = piles[i] + suf[i+1];
        }
        dp =  new int[n][n+1];
        return solve(0,1);

    }
    public int solve(int i,int m){
        if(i + 2*m >= n)
            return suf[i];
        if(dp[i][m] != 0)
            return dp[i][m];
        int best =0;
        for(int x=1;x<=2*m;x++){
            best = Math.max(best, suf[i] - solve(i+x,Math.max(x,m)));
        }
        return dp[i][m] = best;
    }
}