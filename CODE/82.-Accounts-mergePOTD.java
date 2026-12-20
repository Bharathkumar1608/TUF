
class Solution {
    static int[] parent;
    static int[] size;

    static int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    static void union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) return;

        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }

    static List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);

                if (map.containsKey(email)) {
                    union(i, map.get(email));
                } else {
                    map.put(email, i);
                }
            }
        }

        ArrayList<TreeSet<String>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(new TreeSet<>());
        }

        for (String email : map.keySet()) {
            int root = find(map.get(email));
            list.get(root).add(email);
        }

        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!list.get(i).isEmpty()) {
                List<String> temp = new ArrayList<>();
                temp.add(accounts.get(i).get(0));
                temp.addAll(list.get(i));
                ans.add(temp);
            }
        }

        return ans;
    }
}
