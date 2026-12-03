class Solution {
    class Pair implements Comparable <Pair>{
        int row ,col,dis;
        Pair(int row , int col , int dis){
            this.row = row;
            this.col = col;
            this.dis = dis;
        }
        public int compareTo(Pair p){
            if(this.dis==p.dis) return this.row-p.row;
            return this.dis - p.dis;
        }
    }
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] ans = new int[m][n];
        for(int[] q : ans) Arrays.fill(q,Integer.MAX_VALUE);
        ans[0][0] =0;
        Queue<Pair> pq  = new PriorityQueue<>();
        pq.add(new Pair(0,0,0));
        while(!pq.isEmpty()){
            Pair top = pq.remove();
            int row = top.row , col = top.col , dis = top.dis;
            if(row==m-1 && col==n-1) break;
            
            if(row>0){
                int e = Math.abs(heights[row-1][col] - heights[row][col]);
                e = Math.max(e,dis);
                if(e<ans[row-1][col]){
                    ans[row-1][col] = e;
                    pq.add(new Pair(row-1,col,e));
                }
            }
             if(row<m-1){
                int e = Math.abs(heights[row+1][col] - heights[row][col]);
                e = Math.max(e,dis);
                if(e<ans[row+1][col]){
                    ans[row+1][col] = e;
                    pq.add(new Pair(row+1,col,e));
                }
            }
            if(col>0){
                int e = Math.abs(heights[row][col-1] - heights[row][col]);
                e = Math.max(e,dis);
                if(e<ans[row][col-1]){
                    ans[row][col-1] = e;
                    pq.add(new Pair(row,col-1,e));
                }
            }
            if(col<n-1){
                int e = Math.abs(heights[row][col+1] - heights[row][col]);
                e = Math.max(e,dis);
                if(e<ans[row][col+1]){
                    ans[row][col+1] = e;
                    pq.add(new Pair(row,col+1,e));
                }
            }
        }
        return ans[m-1][n-1];
    }
}