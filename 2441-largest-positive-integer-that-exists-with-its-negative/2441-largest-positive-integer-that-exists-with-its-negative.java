class Solution {
    public int findMaxK(int[] nums) {
        int max = -1;
        Set<Integer> set = new HashSet<>();
        for(int e : nums){
            set.add(e);
        }
        for(int e : nums){
            if(e > 0 && set.contains(-e)){
                max = Math.max(e , max);
            }
        }
        return max;
    }
}