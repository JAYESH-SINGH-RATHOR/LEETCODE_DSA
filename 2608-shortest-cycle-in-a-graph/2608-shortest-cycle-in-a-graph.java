class Solution {
    public int findShortestCycle(int n, int[][] edges) {
        int res = Integer.MAX_VALUE;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int[] parent = new int[n];
        int[] dist = new int[n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(visited, false);
            Arrays.fill(parent, -1);
            Arrays.fill(dist, 0);

            Queue<Integer> q = new LinkedList<>();
            visited[i] = true;
            dist[i] = 0;
            q.add(i);

            while (!q.isEmpty()) {
                int curr = q.remove();

                for (int e : adj.get(curr)) {
                    if (!visited[e]) {
                        visited[e] = true;
                        dist[e] = dist[curr] + 1;
                        parent[e] = curr;
                        q.add(e);
                    } else if (e != parent[curr]) {
                        int cycle = dist[curr] + dist[e] + 1;
                        res = Math.min(cycle, res);
                    }
                }
            }
        }

        return res == Integer.MAX_VALUE ? -1 : res;
    }
}
