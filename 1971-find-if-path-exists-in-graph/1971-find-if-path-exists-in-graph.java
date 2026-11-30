class Solution {
    public void bfs(int i , boolean[] vis , List<List<Integer>> adj){
        vis[i] = true;
        
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size()>0){
            int front = q.remove();
            for(int ele : adj.get(front))
                if(!vis[ele]){
                    q.add(ele);
                    vis[ele] = true;
                }
            }
        }
    
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean[] vis = new boolean[n];
        vis[source] = true;
        List<List<Integer>> arr = new ArrayList<>();
        for(int i=0;i<n;i++) arr.add(new ArrayList<>());
        for(int i=0;i<edges.length;i++){
           int a =  edges[i][0];
           int b =  edges[i][1];
           arr.get(a).add(b);
           arr.get(b).add(a);

        }
        bfs(source,vis,arr);
       
        return vis[destination];

    }
}