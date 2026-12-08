class Solution {
    public int minimumBuckets(String hamsters) {
        char input[] = hamsters.toCharArray();
        int n = hamsters.length();
        int count = 0;
        for(int i = 0; i < n; i++){
            if(input[i] == 'H'){
                if(i > 0 && input[i - 1] == 'B'){
                    continue;
                }else if(i  + 1 < n && input[i + 1] == '.'){
                    input[i + 1] = 'B';
                    count++;
                }else if(i - 1 >= 0  && input[i - 1] == '.'){
                    input[i - 1] ='B';
                    count++;
                }else{
                    return -1;
                }
            }
        }
        return count;
    }
}