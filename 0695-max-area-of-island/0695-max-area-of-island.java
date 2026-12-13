class Solution {
    public int maxAreaOfIsland(int[][] grid) {
     int n = grid.length;
     int m = grid[0].length;
     boolean visited[][] = new boolean[n][m];
     Queue<int[]> q = new LinkedList<>();
     int maxcount = 0;
     int dr[] = {0 , 0 , 1 , -1};
     int dc[] = {-1 , 1 , 0 , 0};
     for(int i = 0; i < n; i++){
        for(int j = 0; j < m; j++){
        int count = 0;
            if(grid[i][j] == 1 && !visited[i][j] ){
                visited[i][j] = true;
                q.add(new int[]{i , j});
                while(!q.isEmpty()){
                    int curr[] = q.remove();
                    count++;
                    int r = curr[0];
                    int c = curr[1];
                    for(int x = 0; x < 4; x++){
                        int nr = r + dr[x];
                        int nc = c + dc[x];
                        if(nr >= 0 && nr < n && nc >= 0 && nc < m && !visited[nr][nc] && grid[nr][nc] == 1){
                            q.add(new int[]{nr , nc});
                            visited[nr][nc]  = true;
                        }
                    }
                }
                maxcount = Math.max(maxcount , count);
            }
        }
     }   
     return maxcount;
    }
}