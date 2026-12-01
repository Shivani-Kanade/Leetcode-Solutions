class Solution {
     private boolean dfs(int[][] graph, int node, int c, int[] color) {
        color[node] = c;

        for (int nbr : graph[node]) {
            if (color[nbr] == -1) {
                if (!dfs(graph, nbr, 1 - c, color)) return false;
            } else if (color[nbr] == c) {
                return false;
            }
        }
        return true;
     }
    public boolean isBipartite(int[][] g) {
        int n = g.length; 
        int[] vis = new int[n];
        Arrays.fill(vis,-1);
        for(int i=0;i<n;i++){
            if(vis[i] ==-1 && !dfs(g,i,0,vis)) return false;      
             }
             return true;
    }
}