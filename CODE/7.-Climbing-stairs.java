class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return rec(n,dp);
    }
    static int rec(int i,int[] dp){
        if(i==0 || i==1){
            return 1;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        return dp[i]=rec(i-1,dp)+rec(i-2,dp);
    }
}