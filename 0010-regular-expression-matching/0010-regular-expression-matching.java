class Solution {
    Boolean[][] dp;
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        dp = new Boolean[m+1][n+1];
        return solve(0,0,s,p);
    }

    boolean solve(int i,int j,String s, String p){
        if(j == p.length())
            return i==s.length();
        if(dp[i][j] != null)
            return dp[i][j];
    
        boolean firstMatch = (i<s.length() && ((s.charAt(i) == p.charAt(j))|| p.charAt(j) == '.'));

        if(j+1 <p.length() && p.charAt(j+1) == '*'){
            dp[i][j] = solve(i,j+2,s,p) || (firstMatch && solve(i+1,j,s,p));
        } else{
            dp[i][j] = firstMatch && solve(i+1,j+1,s,p);
        }
        return dp[i][j];
    }
}