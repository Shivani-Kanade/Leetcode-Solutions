class Solution {
   
    public int[] xorQueries(int[] arr, int[][] que) {
        int[] ans = new int[que.length];
        for(int i=1;i<arr.length;i++){
            arr[i] ^=arr[i-1];
        }
        for(int i=0;i<que.length;i++){
            int left = que[i][0];
            int right = que[i][1];
          if(left!=0)  ans[i] = arr[left -1 ] ^ arr[right];
          else ans[i] = arr[right];
        }
        return ans;
    }
}