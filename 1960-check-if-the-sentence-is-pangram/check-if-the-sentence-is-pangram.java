class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean []vis=new boolean[26];
        for(int i=0;i<sentence.length();i++){

            


            char ch=sentence.charAt(i);

            if(ch>='A' && ch<='Z'){
                vis[ch-'A']=true;
            }
            else if(ch>='a' && ch<='z'){
                vis[ch-'a']=true;
            }
        }
        for(int i=0;i<26;i++){
            if(!vis[i]){
                return false;
            }
            
        }
        return true;
        
    }
}