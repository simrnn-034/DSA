class Solution {
    public int[][] generateMatrix(int n) {
        int mat[][]=new int [n][n];
        int scol=0;
        int ecol=n-1;
        int srow=0;
        int erow=n-1;
        int num=1;
        while(srow<=erow && scol<=ecol){
        for(int i=scol;i<=ecol;i++){
            mat[srow][i]=num++;
        }
        for(int i=srow+1;i<=erow;i++){
            mat[i][ecol]=num++;
        }
        for(int i=ecol-1;i>=scol;i--){
            if(srow==erow){
                break;
            }
            mat[erow][i]=num++;
        }
        for(int i=erow-1;i>srow;i--){
            if(scol==ecol){
                break;
            }
            mat[i][scol]=num++;
        }
        srow++;
        ecol--;
        scol++;
        erow--;
        }
        return mat;
    }
}