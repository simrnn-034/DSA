class Solution {
    public String removeOuterParentheses(String s) {
            int open=0;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='(' && open++ > 0){
                sb.append(ch);
            }
            if(ch==')' && open-- >1){
                sb.append(ch);
            }
        }
        return sb.toString();
         
      }

    }
