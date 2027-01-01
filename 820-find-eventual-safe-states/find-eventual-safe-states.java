class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> res = new ArrayList<>();
        int n = graph.length;
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            rev.add(new ArrayList<>());
        }
        int outdegree[] = new int[n];
        for(int i = 0; i < n; i++){
            outdegree[i] = graph[i].length;
            for(int e : graph[i]){
                rev.get(e).add(i);
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++){
            if(outdegree[i] == 0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int curr = q.remove();
            res.add(curr);
            for(int e : rev.get(curr)){
                outdegree[e]--;
                if(outdegree[e] == 0){
                    q.add(e);
                }
            }
        }
        Collections.sort(res);
        return res;
    }
}