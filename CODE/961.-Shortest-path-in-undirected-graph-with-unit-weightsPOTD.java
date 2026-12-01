= new LinkedList<>();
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
