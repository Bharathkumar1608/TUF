class Solution {
    public int majorityElement(int[] nums) {
        int cur=nums[0];
        int cnt=1;
        int n=nums.length;
        for(int i=1;i<n;i++){
            if(cur==nums[i]){
                cnt++;
            }
            else{
                cnt--;
            }
            if(cnt==0){
                cur=nums[i];
                cnt=1;
            }
        }
        return cur;
    }
}