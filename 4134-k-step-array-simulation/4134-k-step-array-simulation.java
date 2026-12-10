class Solution {
    public int[] simulateArray(int[] nums, int k) {
       int update[] = new int[nums.length];
       for(int i = 0; i < k; i++){
        for(int j = 0; j < nums.length; j++){
            update[j] = nums[j];
            if(j > 0 && nums[j] > nums[j - 1]){
                update[j] += 1;
            }
            if(j < nums.length - 1 && nums[j] <= nums[j + 1]){
                update[j] -= 1;
            }
        }
        for(int m = 0; m < nums.length; m++){
            nums[m] = update[m];
        }
       }
       return nums;
    }
}