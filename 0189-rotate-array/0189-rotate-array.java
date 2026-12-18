class Solution {
    public void rotate(int[] nums, int k) {
         if (k == 0) return;
        Queue<Integer> q = new LinkedList<>();
        k = k % nums.length;
        int n = nums.length - k;
        for(int i = n; i < nums.length; i++){
            q.add(nums[i]);
        }
        for(int i = 0; i < n; i++){
            q.add(nums[i]);
        }
        int idx = 0;
        while(!q.isEmpty()){
            nums[idx++] = q.remove();
        }
    }
}