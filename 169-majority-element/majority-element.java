class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer , Integer> map  =new HashMap<>();
        int minele = nums.length / 2;
        for(int e :nums){
            if(!map.containsKey(e)){
                map.put(e , 1);
            }else{
                int freq = map.get(e);
                map.put(e , freq + 1);
            }
        }
        for(int e : map.keySet()){
            if(map.get(e) > minele){
                return e;
            }
        }
        return -1;
    }
}