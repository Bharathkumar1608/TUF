class Solution {
    public int[] shortestPath(int[][] edges, int N, int M) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < M; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] dist = new int[N];

        for(int i = 0; i < N; i++) {
            dist[i] = Integer.MAX_VALUE;
        }

        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        dist[0] = 0;

        while(!q.isEmpty()) {
            int node = q.poll();

            for(int x : adj.get(node)) {
                if(dist[node] + 1 < dist[x]) {
                    dist[x] = dist[node] + 1;
                    q.add(x);
                }
            }
        }

        for(int i = 0; i < N; i++) {
            if(dist[i] == Integer.MAX_VALUE) {
                dist[i] = -1;
            }
        }

        return dist;
    }
}
