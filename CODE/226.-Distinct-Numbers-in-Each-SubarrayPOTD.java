class Solution {
    public List<Integer> distinctNumbers(int[] nums, int k) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        for (int i = 0; i < k; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        ans.add(map.size());

        for (int i = k; i < n; i++) {
            int out = nums[i - k];

            map.put(out, map.get(out) - 1);

            if (map.get(out) == 0) {
                map.remove(out);
            }

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            ans.add(map.size());
        }

        return ans;
    }
}