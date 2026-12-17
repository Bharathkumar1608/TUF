class Solution {
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        int[] previous = new int[W + 1];

        for (int i = 0; i < n; i++) {
            int[] current = new int[W + 1];

            for (int capacity = 0; capacity <= W; capacity++) {
                current[capacity] = previous[capacity];

                if (wt[i] <= capacity) {
                    current[capacity] = Math.max(
                        current[capacity],
                        val[i] + previous[capacity - wt[i]]
                    );
                }
            }

            previous = current;
        }

        return previous[W];
    }
}