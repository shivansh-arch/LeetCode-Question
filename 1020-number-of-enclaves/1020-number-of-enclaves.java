class Solution {
    void helper(int i,int j,int [][]vis){
        
        if(i<0 || i>=vis.length || j<0 || j>=vis[0].length || vis[i][j]==0)return ;
        vis[i][j]=0;
        helper(i+1,j,vis);
        helper(i-1,j,vis);
        helper(i,j+1,vis);
        helper(i,j-1,vis);
    }
    public int numEnclaves(int[][] grid) {
        int rows=grid.length;
        int cols=grid[0].length;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(i==0||i==rows-1||j==0||j==cols-1){
                     if(grid[i][j]==1){
                    helper(i,j,grid);
                     }
                }
        

            }
        }
        int en=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]==1){
                    en++;
                }
            }
        }
        return en;
        
    }
}