class Solution {
    public int subarraySum(int[] nums, int k) {
        int l=0;
        int n=nums.length;
        int sum=0;
        int cnt=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            while(sum>k){
                sum-=nums[l];
                l++;
            }
            if(sum==k){
                cnt++;
            }
            
        }
        return cnt;
    }
}