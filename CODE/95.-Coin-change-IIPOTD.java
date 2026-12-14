class Solution {
    public int count(int[] coins, int N, int amount) {
        int n=coins.length;
        return rec(n-1,coins,amount);
    }
    static int rec(int ind,int[] arr,int target){
        if(target==0){
            return 1;
        }
        if(ind<0){
            return 0;
        }
        if(target<0){
            return 0;
        }
        return rec(ind,arr,target-arr[ind])+rec(ind-1,arr,target);
    }
}
