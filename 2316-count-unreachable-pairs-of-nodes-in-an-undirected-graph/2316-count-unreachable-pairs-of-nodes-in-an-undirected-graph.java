class Solution {
    public long countPairs(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        boolean visited[] = new boolean[n];
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int e[] : edges){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        long count = 0;
        long remaining = n;
       Queue<Integer> q = new LinkedList<>();
       for(int i = 0; i < n; i++){
        if(!visited[i]){
            visited[i] = true;
            q.add(i);
            int size = 0;
            while(!q.isEmpty()){
                int curr = q.remove();
                size++;
                for(int e : adj.get(curr)){
                    if(!visited[e]){
                        visited[e] = true;
                        q.add(e);
                    }
                }
            }
            remaining -= size;
            count += size * remaining;
        }
       }
       return count;
    }
}