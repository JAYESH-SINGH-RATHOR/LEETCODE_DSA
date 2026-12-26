class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=  new ArrayList<>();
        Map<Integer , Integer> map = new HashMap<>();
        for(int e : bulbs){
            if(!map.containsKey(e)){
                map.put(e , 1);
            }else{
                int freq = map.get(e);
                map.put(e , freq + 1);
            }
        }       
        for(int e : map.keySet()){
            if(map.get(e) % 2== 1){
                res.add(e);
            }
        }
        Collections.sort(res);
        return res;
    }
}