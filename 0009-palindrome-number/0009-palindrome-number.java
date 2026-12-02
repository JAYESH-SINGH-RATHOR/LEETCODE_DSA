class Solution {
    public boolean isPalindrome(int x) {
        int original = x;
        int palindorme = 0;
        while(x > 0){
            int divisor = x % 10;
            palindorme = palindorme * 10 + divisor;
            x /= 10;
        }
        return (original == palindorme);
    }
}