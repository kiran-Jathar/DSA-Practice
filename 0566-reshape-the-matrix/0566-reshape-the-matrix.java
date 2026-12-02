class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        
        int row=mat.length;
        int col=mat[0].length;

        int temp[]=new int[row*col];

        if((row*col) != (r*c)) return mat;

        int ans[][]=new int [r][c];
        
        int ptr=0;

        for(int i=0;i<row;i++){

            for(int j=0;j<col;j++){
 
               temp[ptr]=mat[i][j];
               ptr++;
            }
        }

        int p=0;

        for(int i=0;i<r;i++){
            
            for(int j=0;j<c;j++){

                ans[i][j]=temp[p];

                p++;
            }
        }

        return ans;

    }
}