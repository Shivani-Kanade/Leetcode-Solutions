  class Solution {
    // List<List<Integer>> res = new ArrayList<>();
    // public List<List<Integer>> subsets(int[] nums) {
    //     List<Integer> sl = new ArrayList<>();
    //     sublist(nums ,sl,0);
    //     return res;
    // }
   // public void sublist(int[] nums , List<Integer> sl , int i){
        // if(nums.length==i){
        //     res.add(new ArrayList<>(sl));
        //     return ;
        // }
        // //pick
        // sl.add(nums[i]);
        // sublist(nums , sl , i+1);
        // //not pick
        // sl.remove(sl.size()-1);
        //  sublist(nums , sl , i+1);

  //  }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans  = new ArrayList<>();
         int n = nums.length;
         int total = 1<<n;
         for(int num=0;num<total;num++){
            List<Integer> list = new ArrayList<>();
            for(int bitIdx=0;bitIdx<n;bitIdx++){
                int mask = (1<<bitIdx);
                if((mask&num)!=0) list.add(nums[bitIdx]);
            }
            ans.add(list);
         }
         return ans;


    }
}
