class Solution {
    public int findCenter(int[][] edges) {
        int curr = 1;
        int n = edges.length + 1;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }
        for(int e[] : edges){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean visited[] = new boolean[n + 1];
         return dfsUtil(1 , adj , visited);
    }
    int dfsUtil(int curr , ArrayList<ArrayList<Integer>> adj , boolean visited[]){
        visited[curr] = true;
        if(adj.get(curr).size() > 1){
            return curr;
        }
        for(int e : adj.get(curr)){
             if(!visited[e]){
                visited[e] = true;
                int centernode = dfsUtil(e , adj , visited);
                if(centernode != -1){
                    return centernode;
                }
             }
        }
        return -1;
    }
}