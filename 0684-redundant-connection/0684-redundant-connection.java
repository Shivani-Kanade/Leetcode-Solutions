class Solution {
    static int[] parent ;
    static  int[] size;
    public void union(int a , int b){
          int u = leader(a);
          int v = leader(b);
          if(u!=v){
            if(size[u]>size[v]){
                parent[v] =u;
                size[u] +=size[v];
            }
            else{
                parent[u] =v;
                size[v] +=size[u];
            }
          }
    }
    public int leader(int a){
        if(parent[a]==a) return a;
        return parent[a]=leader(parent[a]);
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n+1];
        size = new int[n+1];
        for(int i=1;i<=n;i++){
            parent[i]=i;
            size[i]=1;
        }
        int[] ans = new int[2];
        for(int[] edge : edges){
            int u = edge[0] , v = edge[1];
            if(leader(u)==leader(v)){
                ans[0] = u;
                ans[1] = v;
                break;
            }
            else union(u,v);
        }
        return ans;
    }
}