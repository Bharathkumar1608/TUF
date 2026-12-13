class Solution {
    public int houseRobber(int[] money) {
        int n=money.length;
        if(n==1){
            return money[0];
        }
        if(n == 2) return Math.max(money[0], money[1]);
        int[] dp=new int[n-1];
        dp[0]=money[0];
        dp[1]=Math.max(money[0],money[1]);
        for(int i=2;i<n-1;i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+money[i]);
        }
        int dp2[]=new int[n];
        dp2[0]=0;
        dp2[1]=money[1];
        dp2[2]=Math.max(money[2],dp2[1]);
        for(int i=3;i<n;i++){
            dp2[i]=Math.max(dp2[i-1],dp2[i-2]+money[i]);
        }
        return Math.max(dp[n-2],dp2[n-1]);
    }
}