class Solution {
    public int findCircleNum(int[][] adj) {
        int m = adj.length;
        int n = adj[0].length;
        boolean[] vis = new boolean[m];
        int count=0;
        for(int i=0;i<m;i++){
            if(!vis[i]){
               bfs(i,vis,adj);
               count++;
            }    
        }
        return count;
    }
    public void bfs(int i , boolean[] vis ,int[][] adj){
        vis[i] = true;
        int n = adj.length;
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size()>0){
            int front = q.remove();
            for(int j =0;j<n;j++){
                if(adj[front][j]==1 && !vis[j]){
                    q.add(j);
                    vis[j] = true;
                }
            }
        }
    }
}