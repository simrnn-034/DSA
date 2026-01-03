import java.util.*;
class Solution {
    public String capitalizeTitle(String title) {
        StringBuilder sb=new StringBuilder();
        StringTokenizer st=new StringTokenizer(title);
        while(st.hasMoreTokens()){
            String word=st.nextToken();
            if(word.length()<=2){
                sb.append(word.toLowerCase());
            }
            else{
                sb.append(Character.toUpperCase(word.charAt(0)));
                sb.append(word.substring(1).toLowerCase());

            }  
            if (st.hasMoreTokens()) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}