class Solution {
    public List<List<String>> solveNQueens(int n) {
      boolean [][]board=new boolean[n][n];
      List<List<String>> ans=new ArrayList<>();
      queens(board,0,ans);  
      return ans;
    }

    public void queens(boolean [][] board,int row,List<List<String>> ans){
        if(row==board.length){
            ans.add(display(board));
            return ;
        }
        for(int i=0;i<board.length;i++){
            if(isSafe(board,row,i)){
            board[row][i]=true;
            queens(board,row+1,ans);
            board[row][i]=false;
            }
        }
    }

    public boolean isSafe(boolean [][]board,int row,int col){
        for(int i=1;i<=row;i++){
            if(board[row-i][col]){
                return false;
            }
        }
        int maxLeft=Math.min(row,col);
        for(int i=1;i<=maxLeft;i++){
            if(board[row-i][col-i]){
                return false;
            }
        }
        int maxRight=Math.min(row,board.length-col-1);
        for(int i=1;i<=maxRight;i++){
            if(board[row-i][col+i]){
                return false;
            }
        }
        return true;
    }

    static List<String> display(boolean[][]board){
        List<String> sol=new ArrayList<>();
        for(int i=0;i<board.length;i++){
            char[]p=new char[board.length];
            Arrays.fill(p,'.');
            for(int j=0;j<board.length;j++){
                if(board[i][j]){
                    p[j]='Q';
                }
            }
            sol.add(new String(p));
        }
        return sol;
    }

}