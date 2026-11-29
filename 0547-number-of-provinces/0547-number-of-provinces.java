class Solution {
    public int findCircleNum(int[][] isConnected) {
       int n = isConnected.length;
       boolean visited[] = new boolean[n];
       int count = 0;
       for(int i = 0; i < n; i++){
        if(!visited[i]){
            dfsUtil(i , isConnected , visited);
            count++;
        }
       }
       return count;
    }
    void dfsUtil(int curr , int isConnected[][] , boolean visited[]){
        visited[curr] = true;
        int n = isConnected.length;
        for(int i = 0; i < n; i++){
            if(!visited[i] && isConnected[i][curr] == 1){
                 dfsUtil(i , isConnected , visited );
            }
        }
    }
}