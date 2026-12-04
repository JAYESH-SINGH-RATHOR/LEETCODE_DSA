class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> res = new ArrayList<>();
        Queue<List<Integer>> q = new LinkedList<>();
        q.add(Arrays.asList(0));
        while (!q.isEmpty()) {
            List<Integer> currPath = q.remove();
            int curr = currPath.get(currPath.size() - 1);
            if (curr == n - 1) {
                res.add(currPath);
                continue;
            }
            for (int e : graph[curr]) {
                List<Integer> nextPath = new ArrayList<>(currPath);
                nextPath.add(e);
                q.add(nextPath);
            }
        }
        
        return res;
    }
}
