// // bruteforce solution 

// class Solution {
//     public long extremumRatioSum(int[] nums) {
//         long ans = 0;
//         for(int i = 0; i < nums.length; i++){
//             int max = nums[i];
//             int min = nums[i];
//            for(int j = i; j < nums.length; j++){
//             min = Math.min(min , nums[j]);
//             max = Math.max(max , nums[j]);
//             ans += (int) min / max;
//            }
//         }
//         return ans;
//     }
// }


// optimzed solution 

class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        int n = nums.length;
        long run = 0;
        for(int i = 0; i < n; i++){
            if(i > 0 && nums[i] == nums[i - 1]){
                run++;;
            }else{
                run = 1;
            }
            ans += run;
        }
        return ans;
    }
}