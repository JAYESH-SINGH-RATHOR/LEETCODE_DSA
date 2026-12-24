// class Solution {
//     public int bulbSwitch(int n) {
//        return (int) Math.sqrt(n);
//     }
// }

class Solution {
    public int bulbSwitch(int n) {
        if(n <= 1){
            return n;
        }
        long left = 1 , right = n;
        long ans = 0;
        while(left <= right){
            long mid = left + (right - left) / 2;
            if(mid * mid <= n){
                ans = mid;
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return (int) ans;
    }
}