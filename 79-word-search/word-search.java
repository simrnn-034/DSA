class Solution {
    public boolean exist(char[][] board, String word) {
        char[] wordArray=word.toCharArray();
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                    if(board[i][j]==wordArray[0] && track(board,wordArray,i,j,0)){
                            return true;
                    }
            }
        }
        return false;
    }


    public boolean track(char[][] board,char[] word,int i,int j,int idx){
            if(idx==word.length){
                return true;
            }
            if(i>=board.length || j>=board[0].length || i<0 || j<0)return false;
            if(board[i][j]!=word[idx]){
                return false;
            }
            char ch=board[i][j];
            board[i][j]='#';

            boolean found=track(board,word,i+1,j,idx+1)|| track(board,word,i,j+1,idx+1) || track(board,word,i-1,j,idx+1) || track(board,word,i,j-1,idx+1);
            board[i][j]=ch;

            return found;
    }
}