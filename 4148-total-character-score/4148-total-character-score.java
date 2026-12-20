class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character, Integer> map = new HashMap<>();
        
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        
        int sum = 0;
        for (int i = 0; i < chars.length(); i++) {
            char ch = chars.charAt(i);
            if (map.containsKey(ch)) {
                sum += Math.min(map.get(ch) , limits[i]);
            }
        }
        
        return sum;
    }
}
