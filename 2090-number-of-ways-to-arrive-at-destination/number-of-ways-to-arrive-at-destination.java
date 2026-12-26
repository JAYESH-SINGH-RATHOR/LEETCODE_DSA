class Solution {
    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for (int[] e : roads) {
            int u = e[0];
            int v = e[1];
            int wt = e[2];
            adj.get(u).add(new int[]{v, wt});
            adj.get(v).add(new int[]{u, wt});
        }

        long[] dist = new long[n];
        int[] ways = new int[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        int mod = 1_000_000_007;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.add(new long[]{0, 0});
        dist[0] = 0;
        ways[0] = 1;

        while (!pq.isEmpty()) {
            long[] curr = pq.remove();
            int currnode = (int) curr[0];
            long wt = curr[1];

            if (wt > dist[currnode]) {
                continue;
            }

            for (int[] e : adj.get(currnode)) {
                int nextnode = e[0];
                long nextwt = e[1];

                if (dist[currnode] + nextwt < dist[nextnode]) {
                    dist[nextnode] = dist[currnode] + nextwt;
                    ways[nextnode] = ways[currnode];
                    pq.add(new long[]{nextnode, dist[nextnode]});
                } else if (dist[currnode] + nextwt == dist[nextnode]) {
                    ways[nextnode] = (int) (((long) ways[nextnode] + ways[currnode]) % mod);
                }
            }
        }

        return ways[n - 1];
    }
}
