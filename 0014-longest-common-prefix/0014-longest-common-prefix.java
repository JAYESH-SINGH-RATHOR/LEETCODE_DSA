class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0){
        return "";
        }
        String res = strs[0];
        int n = strs.length;
        for(int i = 0; i < n; i++){
            String newstr = strs[i];
            int minlen = Math.min(newstr.length() , res.length());
            String curr ="";
            for(int j = 0 ; j < minlen; j++){
                if(newstr.charAt(j) == res.charAt(j)){
                    curr += res.charAt(j);
                }else{
                    break;
                }
            }
            res = curr;
        }
        return res;
    }
}