class Solution {
    public int maxProduct(int[] nums) {
        int n=nums.length;
        int maxpro=nums[0];
        int mx=nums[0];
        int mn=nums[0];
        for(int i=1;i<n;i++){
            int temp=mx;
            mx=Math.max(nums[i],Math.max(nums[i]*mx,mn*nums[i]));
            mn=Math.min(nums[i],Math.min(temp*nums[i],mn*nums[i]));
            maxpro=Math.max(maxpro,mx);

        }
        return maxpro;
    }
}