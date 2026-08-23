class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans=new ArrayList<>();
        int srow=0;
        int erow=matrix.length-1;
        int scol=0;
        int ecol=matrix[0].length-1;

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
            srow++;
            ecol--;
            erow--;
        }
        return ans;
    }
}