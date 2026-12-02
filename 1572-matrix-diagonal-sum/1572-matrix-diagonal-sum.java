class Solution {
    public int diagonalSum(int[][] mat) {
        int row= mat.length;
        int col= mat.length;
        int sum=0;
        boolean arr[][]= new boolean[row][col];

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                if(i==j && arr[i][j]==false){
                    sum+=mat[i][j];
                    arr[i][j]=true;
                }
            }
        }

        int i=0;
        int j=mat[0].length-1;

        while(i<mat.length){

            if(arr[i][j]==false){
                sum+=mat[i][j];
                arr[i][j]=true;
            }
            i++;
            j--;
        }
        

        return sum;
    }
}