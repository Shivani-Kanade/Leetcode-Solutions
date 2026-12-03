class Solution {
    class Pair implements Comparable<Pair>{
        int node ,  time;
        Pair(int node , int time){
            this.node=node;
            this.time = time;
        }
        public int compareTo(Pair p){
            return this.time - p.time;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<List<Pair>> list = new ArrayList<>();
        for(int i=0;i<=n;i++) list.add(new ArrayList<Pair>());

        for(int i=0;i<times.length;i++){
            int u = times[i][0] , v = times[i][1] , w = times[i][2];
            list.get(u).add(new Pair(v,w));
        }
        int[] ans = new int[n+1];
        Arrays.fill(ans,Integer.MAX_VALUE);
        ans[k] =0;
        Queue<Pair> que = new PriorityQueue<>();
        que.add(new Pair(k,0));
        while(que.size()>0){
            Pair top = que.remove();
            int node = top.node , time = top.time;
            if(time> ans[node]) continue;
            for(Pair p : list.get(node)){
              int ttime = p.time + time;
              if(ttime<ans[p.node]){
                ans[p.node] = ttime;
                que.add(new Pair(p.node , ttime));
              }
            }
        }
    int max = 0;
    for(int i=1;i<=n;i++){
    if(ans[i] == Integer.MAX_VALUE) return -1;
    max = Math.max(max,ans[i]);
    }
    return max;


    }
}