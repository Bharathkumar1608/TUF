class Solution {
    public int uniquePaths(int m, int n) {
        int[][] arr=new int[m][n];
        int[][] dp=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return rec(arr,0,0,dp);
    }
    static int rec(int[][] arr,int i,int j,int[][] dp){
        if(i>=arr.length || j>=arr[0].length){
            return 0;
        }
        if(i==arr.length-1 || j==arr[0].length){
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        // int d=rec(arr,i+1,j);
        // int r=rec(arr,i,j+1);
        return dp[i][j]=(rec(arr,i+1,j,dp)+rec(arr,i,j+1,dp));
    }
}