
import java.util.StringTokenizer;
class Solution {
    public int lengthOfLastWord(String s) {
     
        StringTokenizer st=new StringTokenizer(s);
        int n=st.countTokens();
        int count=0;
        int index=0;
        while(st.hasMoreTokens()){
            
            String words=st.nextToken();
            if(index==n-1){
                count=words.length();
            }
            index++;

        }
     return count;
        }
    }
