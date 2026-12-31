class Solution {
    public int maxSubArray(int[] nums) {
        int max=nums[0];
        int sum=0;
        int l=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            max=Math.max(sum,max);
            while(sum<0){
                sum=0;
            }
            //max=Math.max(sum,max);
        }
        return max;
    }
}