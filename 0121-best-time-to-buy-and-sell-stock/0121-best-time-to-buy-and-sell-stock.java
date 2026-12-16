class Solution {
    public int maxProfit(int[] arr) {
        int n = arr.length;
        int sell = Integer.MAX_VALUE;
        int p = 0 , op=0;
        for(int i=0;i<n;i++){
            if(arr[i] < sell){
                sell = arr[i];
            }
            p = arr[i]-sell;
            if(op<p) op = p;

        }
        return op;
    }
}