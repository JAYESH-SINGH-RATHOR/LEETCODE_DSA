class Solution {
    public int findDuplicate(int[] nums) {
        int freq[] = new int[nums.length];
        for(int e : nums){
            freq[e]++;
            if(freq[e] > 1){
                return e;
            }
        }
        return -1;
    }
}