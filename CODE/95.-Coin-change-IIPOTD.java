class Solution {
    public int count(int[] coins, int N, int amount) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans=rec(n-1,coins,amount,dp);
        int mod=1000000007;
        return ans%mod;
    }
    static int rec(int ind,int[] arr,int target,int[][] dp){
        int mod=1000000007;
        if(target==0){
            return 1; 
        }
        if(ind<0){
            return 0;
        }
        if(target<0){
            return 0;
        }
        if(dp[ind][target]!=-1){
            return dp[ind][target];
        }
        int t=rec(ind,arr,target-arr[ind],dp);
        int nt=rec(ind-1,arr,target,dp);
        return dp[ind][target]=(t+nt)%mod;
    }
}
