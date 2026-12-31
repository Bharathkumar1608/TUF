class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int l=0;
        int sum=0;
        int cnt=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            while(sum>goal){
                sum-=nums[l];
                l++;
            }
            if(sum==goal){
                cnt++;
            }
        }
        return cnt;
    }
}