// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         int n = words.length;
//         StringBuilder sb = new StringBuilder();
//         for(int i = 0; i < n; i++){
//             sb.append(words[i]);
//             if(sb.length() == s.length()){
//                 return true;
//             }
//         }
//         return false;
//     }
// }


class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int left = 0;
        int right = 0;
        while (left < s.length() && right < words.length) {
            String str = words[right];
            for (int i = 0; i < str.length(); i++) {
                if (left == s.length() || s.charAt(left) != str.charAt(i)) {
                    return false;
                }
                left++;
            }
            right++;
        }
        return left == s.length();
    }
}
