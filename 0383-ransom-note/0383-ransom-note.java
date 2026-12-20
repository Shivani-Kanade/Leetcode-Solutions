class Solution {
    public boolean canConstruct(String s, String m) {
        HashMap<Character ,Integer > map1 = new HashMap<>();
        HashMap<Character , Integer> map2 = new HashMap<>();
        for(char c : s.toCharArray()){
            map1.put(c , map1.getOrDefault(c , 0)+1);
        }
        for(char c : m.toCharArray()){
            map2.put(c , map2.getOrDefault(c , 0)+1);
        }
         for(char key : map1.keySet()){
            if(!map2.containsKey(key)) return false;
            if(map1.get(key) > map2.get(key)) return false;
         }
         return true;
    }
}