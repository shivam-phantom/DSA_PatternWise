class Solution {
    Integer dp[][][];
    public int maxProfit(int[] prices) {
        int k =2;
        int n = prices.length;
        if(n<=1)
            return 0;
        
        if(k>=n/2){
            int profit = 0;
            for(int i=1;i<n;i++){
                if(prices[i]>prices[i-1])
                    profit += (prices[i]-prices[i-1]);
            }
            return profit;
        }
        dp = new Integer[n][2][k];
        return solve(0,1,k-1,prices);
    }
    public int solve(int i, int canBuy, int k, int[] prices){
        if(i==prices.length || k<0)
            return 0;
        if(dp[i][canBuy][k] != null)
            return dp[i][canBuy][k];
        int profit;
        if(canBuy == 1){
            int skip = solve(i+1,1,k,prices);
            int buy = -prices[i] + solve(i+1,0,k,prices);
            profit = Math.max(skip,buy);
        } else{
            int sell = prices[i] + solve(i+1,1,k-1,prices);
            int hold = solve(i+1,0,k,prices);
            profit = Math.max(sell,hold);
        }
        return dp[i][canBuy][k] = profit;
    }
}