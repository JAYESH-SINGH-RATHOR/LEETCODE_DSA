class Solution {
    public int maximumGap(int[] nums) {
        if(nums.length < 2){
            return 0;
        }
        Arrays.sort(nums);
        int gap = 0;
        int maxgap = 0;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] > nums[i - 1]){
                gap = nums[i] - nums[i - 1];
            }
            maxgap = Math.max(maxgap , gap);
        }
        return maxgap;
    }
}