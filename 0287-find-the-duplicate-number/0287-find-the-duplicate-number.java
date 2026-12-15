// class Solution {
//     public int findDuplicate(int[] nums) {
//         int freq[] = new int[nums.length];
//         for(int e : nums){
//             freq[e]++;
//             if(freq[e] > 1){
//                 return e;
//             }
//         }
//         return -1;
//     }
// }

// optimized version using binary search 

class Solution {
    public int findDuplicate(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while(left < right){
            int mid = left + (right - left) / 2;
            if(checkdups(mid , nums)){
                right = mid;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
    boolean checkdups(int curr , int nums[]){
        int count = 0;
        for(int e : nums){
            if(e <= curr){
                count++;
            }
        }
        return count > curr;
    }
}