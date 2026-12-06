class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        List<List<Integer>> res = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int e[] : edges){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            // adj.get(v).add(u);
        }
        for(int i = 0; i < n; i++){
            res.add(new ArrayList<>());
        }
        for(int i = 0; i < n; i++){
            boolean visited[] = new boolean[n];
            if(!visited[i]){
                visited[i] = true;
                q.add(i);
                while(!q.isEmpty()){
                    int curr = q.remove();
                    for(int e  : adj.get(curr)){
                        if(!visited[e]){
                            visited[e] = true;
                            q.add(e);
                            res.get(e).add(i);
                        }
                    }
                }
            }
        }
        return res;
    }
}