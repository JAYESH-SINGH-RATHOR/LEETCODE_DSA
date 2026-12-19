// // using bfs 
// class Solution {
//     public boolean validPath(int n, int[][] edges, int source, int destination) {
//         boolean visited[] = new boolean[n];
//         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
//         for(int i = 0; i < n; i++){
//             adj.add(new ArrayList<>());
//         }
//         for(int e[] : edges){
//             int u = e[0];
//             int v = e[1];
//             adj.get(u).add(v);
//             adj.get(v).add(u);
//         }
//         Queue<Integer> q = new LinkedList<>();
//         q.add(source);
//         while(!q.isEmpty()){
//             int curr = q.remove();
//             if(curr == destination){
//                 return true;
//             }
//             for(int e : adj.get(curr)){
//                 if(!visited[e]){
//                     visited[e] = true;
//                     q.add(e);
//                 }
//             }
//         }
//         return false;
//     }
// }


// using dfs 

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
       if (source == destination) {
            return true;
        }
        boolean visited[] = new boolean[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int e[] : edges){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        if(dfsUtil(source , adj , visited , destination)){
            return true;
        }
        return false;
    }
    boolean dfsUtil(int src , ArrayList<ArrayList<Integer>> adj , boolean visited[] , int dest){
        visited[src] = true; 
        for(int e : adj.get(src)){
            if(e == dest){
                return true;
            }
            if(!visited[e]){
                if(dfsUtil(e , adj , visited , dest)){
                    return true;
                }
            }
        }
        return false;
    }
}