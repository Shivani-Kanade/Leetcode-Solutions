class Solution {
    class Triplet implements Comparable<Triplet>{
        int node , cost , stop;
        Triplet( int node , int cost , int stop){
            this.node = node;
            this.cost = cost;
            this.stop=stop;
        }
        public int compareTo(Triplet p){
            if(this.stop==p.stop) return this.cost - p.cost;
            return this.stop - p.stop;
        }
    }
    class Pair {
        int node , cost;
        Pair( int node , int cost){
            this.node = node;
            this.cost = cost;
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int i=0;i<flights.length;i++){
            int from = flights[i][0] , to = flights[i][1] , price = flights[i][2];
            adj.get(from).add(new Pair(to,price));
        }
        int[] ans = new int[n];
        Arrays.fill(ans,Integer.MAX_VALUE);
        ans[src]=0;
        Queue<Triplet> pq = new PriorityQueue<>();
        pq.add(new Triplet(src,0,0));
        while(!pq.isEmpty()){
            Triplet top = pq.remove();
            int node = top.node , cost = top.cost , stops = top.stop;
            if(k+1==stops) continue;
            for(Pair p : adj.get(node)){
                int ttcost = p.cost + cost;
                if(ttcost<ans[p.node]){
                    ans[p.node] = ttcost;
                    pq.add(new Triplet(p.node , ttcost , stops+1));
                }
            }

        }
        return ans[dst]==Integer.MAX_VALUE ? -1 : ans[dst];
    }
}