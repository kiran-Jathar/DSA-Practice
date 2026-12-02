class Solution {
    public int islandPerimeter(int[][] grid) {
        
        int row=grid.length;
        int col=grid[0].length;
        int ans=0;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1){
                    ans+=4;

                    if(i>=1 && grid[i-1][j]==1){
                        ans-=2;                      
                    }

                    if(j<col-1 && grid[i][j+1]==1){
                        ans-=2;
                    }

                }
            }
        }
        return ans;
    }
}