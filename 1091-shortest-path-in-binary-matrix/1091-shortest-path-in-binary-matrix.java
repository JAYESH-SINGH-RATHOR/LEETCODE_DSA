class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        if (grid[0][0] == 1 || grid[n - 1][m - 1] == 1) {
            return -1;
        }
        int count = 1;
        int[] dr = { -1, -1, -1, 0, 0, 1, 1, 1 };
        int[] dc = { -1, 0, 1, -1, 1, -1, 0, 1 };
        boolean visited[][] = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] { 0, 0 });
        visited[0][0] = true;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int x = 0; x < size; x++) {
                int curr[] = q.remove();
                int r = curr[0];
                int c = curr[1];
                if(r == n - 1 && c == m - 1){
                    return count;
                }
                for (int k = 0; k < 8; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m && !visited[nr][nc] && grid[nr][nc] == 0) {
                        visited[nr][nc] = true;
                        q.add(new int[] { nr, nc });
                    }
                }
            }
                count++;
        }
        return -1;
    }
}