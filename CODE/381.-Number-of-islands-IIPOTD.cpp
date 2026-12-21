
class Solution {
    public List<Integer> numOfIslands(int n, int m, int[][] A) {
        List<Integer> ans = new ArrayList<>();

        int[] parent = new int[n * m];
        int[] size = new int[n * m];

        for (int i = 0; i < n * m; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[][] dir = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        boolean[][] vis = new boolean[n][m];

        int count = 0;

        for (int[] a : A) {
            int r = a[0];
            int c = a[1];

            if (vis[r][c]) {
                ans.add(count);
                continue;
            }

            vis[r][c] = true;
            count++;

            int node = r * m + c;

            for (int[] d : dir) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m && vis[nr][nc]) {
                    int adjNode = nr * m + nc;

                    int p1 = find(parent, node);
                    int p2 = find(parent, adjNode);

                    if (p1 != p2) {
                        if (size[p1] < size[p2]) {
                            parent[p1] = p2;
                            size[p2] += size[p1];
                        } else {
                            parent[p2] = p1;
                            size[p1] += size[p2];
                        }

                        count--;
                    }
                }
            }

            ans.add(count);
        }

        return ans;
    }

    public int find(int[] parent, int node) {
        if (parent[node] != node) {
            parent[node] = find(parent, parent[node]);
        }

        return parent[node];
    }
}
