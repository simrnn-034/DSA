class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans=new ArrayList<>();
        int n=matrix.length;
        int m=matrix[0].length;
        int srow=0;
        int erow=n-1;
        int scol=0;
        int ecol=m-1;
        while(srow<=erow && scol<=ecol){
            for(int i=scol;i<=ecol;i++){
                ans.add(matrix[srow][i]);
            }
            for(int i=srow+1;i<=erow;i++){
                ans.add(matrix[i][ecol]);
            }
            for(int i=ecol-1;i>=scol;i--){
                if(srow<erow){
                    ans.add(matrix[erow][i]);
                }
            }
            for(int i=erow-1;i>srow;i--){
                if(scol<ecol){
                    ans.add(matrix[i][scol]);
                }
            }
            scol++;
            ecol--;
            srow++;
            erow--;
        }
        return ans;
    }
}