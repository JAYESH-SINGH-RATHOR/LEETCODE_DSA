class Solution {
    public int minimumEffortPath(int[][] heights) {
      int n = heights.length;
      int m = heights[0].length;
      int dist[][] = new int[n][m];
      int dr[] = {0 , 0 , 1, -1};
      int dc[] = {-1 , 1, 0 , 0};
      Queue<int[]> q = new LinkedList<>();
      q.add(new int[]{0 , 0});
      for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
      dist[0][0] = 0;
      while(!q.isEmpty()){
        int curr[] = q.remove();
        int r = curr[0];
        int c = curr[1];
        for(int x = 0; x < 4; x++){
            int nr = r + dr[x];
            int nc = c + dc[x];
            if(nr >= 0 && nr < n && nc >= 0 && nc < m){
                int diff = Math.abs(heights[r][c] - heights[nr][nc]);
                int newcost = Math.max(diff , dist[r][c]);
                if(dist[nr][nc] > newcost){
                    dist[nr][nc] = newcost;
                    q.add(new int[]{nr , nc});
                }
            }
        }
      }  
      return dist[n - 1][m - 1];
    }
}