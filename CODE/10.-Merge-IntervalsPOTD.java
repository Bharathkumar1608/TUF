class Solution {
    public List<List<Integer>> merge(List<List<Integer>> intervals) {
        Collections.sort(intervals, (a, b) -> a.get(0) - b.get(0));

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < intervals.size(); i++) {
            int start = intervals.get(i).get(0);
            int end = intervals.get(i).get(1);

            if (ans.size() == 0 || ans.get(ans.size() - 1).get(1) < start) {
                List<Integer> temp = new ArrayList<>();
                temp.add(start);
                temp.add(end);
                ans.add(temp);
            } else {
                ans.get(ans.size() - 1).set(1,
                    Math.max(ans.get(ans.size() - 1).get(1), end));
            }
        }

        return ans;
    }
}