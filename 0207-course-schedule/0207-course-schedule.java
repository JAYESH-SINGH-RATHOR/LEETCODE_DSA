class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean visited[] = new boolean[numCourses];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }
        boolean pathvisited[] = new boolean[numCourses];
        for(int e[] : prerequisites){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
        }
        for(int i = 0; i < numCourses; i++){
            if(!visited[i]){
                if(dfsUtil(i , visited , adj , pathvisited)){
                    return false;
                }
            }
        }
        return true;
    }
    boolean dfsUtil(int curr , boolean visited[] , ArrayList<ArrayList<Integer>> adj , boolean pathvisited[]){
        visited[curr] = true;
        pathvisited[curr] = true;
        for(int e : adj.get(curr)){
            if(pathvisited[e]){
                return true;
            }
            if(!visited[e]){
                visited[e] = true;
                if(dfsUtil(e , visited, adj , pathvisited)){
                    return true;
                }
            }
        }
        pathvisited[curr] = false;
        return false;
    }
}