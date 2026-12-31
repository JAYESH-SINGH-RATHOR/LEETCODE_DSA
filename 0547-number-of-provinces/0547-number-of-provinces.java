class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean visited[] = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                dfsUtil(i , visited , isConnected);
                count++;
            }
        }
        return count;
    }
    void dfsUtil(int curr , boolean visited[] , int res[][]){
        visited[curr] = true;
        int n = res.length;
        for(int i = 0; i < n; i++){
            if(!visited[i] && res[i][curr] == 1){
                visited[i] = true;
                dfsUtil(i , visited , res);
            }
        }
    }
}