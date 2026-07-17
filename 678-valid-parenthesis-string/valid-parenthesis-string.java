class Solution {
    public boolean checkValidString(String s) {
        int minopen=0;
        int maxopen=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                minopen++;
                maxopen++;
            }
            if(ch==')'){
                maxopen--;
                minopen--;
            }
            if(ch=='*'){
                minopen--;
                maxopen++;
            }

            if(maxopen<0){
                return false; //mtlb ( eh wala jyada hoge
            }
            if(minopen<0){
                minopen=0; //kynki it cant be negative
            }
        }
        if(minopen==0){
            return true;
        }
        return false;
    }
}