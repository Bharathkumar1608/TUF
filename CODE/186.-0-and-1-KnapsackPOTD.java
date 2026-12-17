++) {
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