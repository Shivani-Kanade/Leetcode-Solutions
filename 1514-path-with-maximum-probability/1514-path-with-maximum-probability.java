class Solution {
    class Pair implements Comparable<Pair>{
        int u ;
        double prob;
        Pair(int u , double prob){
            this.u = u ;
            this.prob = prob;
        }
        public int compareTo(Pair p){
            if(this.prob==p.prob) return this.u-p.u;
            return Double.compare(this.prob,p.prob);
        }

    }
    public double maxProbability(int n, int[][] edges, double[] succProb, int st, int end) {
        List<List<Pair>> list = new ArrayList<>();
        int a = edges.length;
        for(int i=0;i<n;i++) list.add(new ArrayList<>());
        for(int i=0;i<a;i++){
             int u = edges[i][0] , v = edges[i][1];
             double prob = succProb[i];
             list.get(u).add(new Pair(v,prob));
             list.get(v).add(new Pair(u,prob));
        }
        double[] ans = new double[n];
        Arrays.fill(ans,0);
        ans[st] =1;
        Queue<Pair> que = new PriorityQueue<>(Collections.reverseOrder());
        que.add(new Pair(st,1));
        while(que.size()>0){
            Pair top = que.remove();
            int u = top.u ;
            double prob = top.prob;
            if(prob < ans[u]) continue;
            for(Pair p : list.get(u)){
              double ttime = p.prob * prob;
              if(ttime  >ans[p.u]){
                ans[p.u] = ttime;
                que.add(new Pair(p.u , ttime));
              }
            }
        }
        return ans[end];

    }
}