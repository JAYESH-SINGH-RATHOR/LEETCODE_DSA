class Solution {
    public int[] singleNumber(int[] nums) {
       int res[] = new int[2];
       Map<Integer , Integer > map = new HashMap<>();
       for(int e : nums){
        if(!map.containsKey(e)){
            map.put(e , 1);
        }else{
            int freq = map.get(e);
            map.put(e , freq + 1);
        }
       } 
       int idx = 0;
       for(int e : nums){
        if(map.get(e) == 1){
            res[idx++] = e;
        }
       }
       return res;
    }
}