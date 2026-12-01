class Solution {
    class Pair{
        int row ,col;
        Pair(int row , int col){
            this.row = row;
            this.col=col;
        }
    }
    public void bfs(char[][] grid , boolean[][] vis , int r , int c){
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> que = new LinkedList<>();
        que.add(new Pair(r,c));
        while(que.size()>0){
            Pair front = que.remove();
            int row = front.row , col = front.col;
            //top row-1 , col
            if(row>0){
                if(!vis[row-1][col] && grid[row-1][col]=='1'){
                    que.add(new Pair(row-1,col));
                    vis[row-1][col] = true;
                }
            }
            //bottom row+1 , col
            if(row+1<m){
                if(!vis[row+1][col] && grid[row+1][col]=='1'){
                    que.add(new Pair(row+1,col));
                    vis[row+1][col] = true;
                }
            }
             //left row , col-1
            if(col>0){
                if(!vis[row][col-1] && grid[row][col-1]=='1'){
                    que.add(new Pair(row,col-1));
                    vis[row][col-1] = true;
                }
            }
            //right row , col+1
            if(col+1<n){
                if(!vis[row][col+1] && grid[row][col+1]=='1'){
                    que.add(new Pair(row,col+1));
                    vis[row][col+1] = true;
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
         int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        int count=0; 
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!vis[i][j] && grid[i][j]!='0'){
                    bfs(grid,vis,i,j);
                    count++;
                }
            }
        }
        return count;       
    }
}