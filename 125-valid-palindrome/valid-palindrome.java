class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
       StringBuilder sb=new StringBuilder();
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(Character.isLetterOrDigit(ch)){
            sb.append(ch);
        }
       }
        String a=sb.toString();
        String b=palindrome(a);
               return a.equals(b);
       

    }
    public String palindrome(String s){
        StringBuilder st=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            st.append(ch);
        }
        return st.toString();
    }
}