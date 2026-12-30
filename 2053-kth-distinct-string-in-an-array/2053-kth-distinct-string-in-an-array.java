class Solution {
    public String kthDistinct(String[] arr, int k) {
       List<String> list = new ArrayList<>();
       Set<String> set = new HashSet<>();
        for(String s : arr){
           if(list.contains(s)){
             list.remove(s);
             set.add(s);
             continue;
           }
           else if(set.contains(s)) continue;
           list.add(s); 
           
        }
        
        return list.size()<k?  "" : list.get(k-1);
    }
}