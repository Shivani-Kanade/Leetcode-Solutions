class Solution {
     class Triplet implements Comparable<Triplet>{
        int node , p, dis;
        Triplet( int node , int p , int dis){
            this.node = node;
            this.p = p;
            this.dis=dis;
        }
         public int compareTo(Triplet p) {
            if(this.dis == p.dis) return this.node - p.node;
            return this.dis - p.dis;
        }
    }
    public int minCostConnectPoints(int[][] points) {
        Queue<Triplet> pq = new PriorityQueue<>();
        pq.add(new Triplet(0,-2,0));
        int sum=0;
        boolean[] vis = new boolean[points.length]; 
        while(!pq.isEmpty()){
             Triplet top = pq.remove();
             int node = top.node ;
             
             int p = top.p;
             int dis= top.dis;
            if(vis[node]) continue;
             sum+=dis;
            
             
             vis[node] = true;
             for(int i=0;i<points.length;i++){
                if(i==node || vis[i] || i==p) continue;
                int x1 = points[node][0] , y1 = points[node][1];
                int x2 = points[i][0] , y2 = points[i][1];
                int mDis = Math.abs((x1-x2))+Math.abs((y1-y2));
                pq.add(new Triplet(i,node,mDis));


             }
        }
        return sum;
    }
}