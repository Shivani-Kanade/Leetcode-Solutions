class Solution {
    public int[] singleNumber(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] arr = new int[2];
        int idx=0;
        for(int ele : nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        for(int m : map.keySet()){
           int fre = map.get(m);
           if(fre==1) arr[idx++] = m;
        }
        return arr;

    }
}