class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer , Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int i : bulbs){
            map.put(i , map.getOrDefault(i,0)+1);
        }
        for(int key : map.keySet()){
            int num = map.get(key);
            if(num%2!=0){
                ans.add(key);
            }
        }
         Collections.sort(ans);
        return ans;
    }
}