class Solution {
    public int numTrees(int n) {
        int dp[] = new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int node = 2;node<=n;node++){
            for(int left=0;left<node;left++){
                int right = node-1-left;
                dp[node] += dp[left] * dp[right];
            }
        }
        return dp[n];
    }
}