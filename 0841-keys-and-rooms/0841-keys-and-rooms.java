class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean visited[] = new boolean[n];
        Queue<Integer> q= new LinkedList<>();
        q.add(0);
        visited[0] = true;
        while(!q.isEmpty()){
            int curr = q.remove();
            for(int e : rooms.get(curr)){
                if(!visited[e]){
                    visited[e] = true;
                    q.add(e);
                }
            }
        }
        for(boolean e : visited){
            if(!e){
                return false;
            }
        }
        return true;
    }
}