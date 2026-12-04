class Solution {
    public void reverseString(char[] s) {
        int n=s.length;
        int j=0;
        char[]str=new char[n];
        for(int i=n-1;i>=0;i--){
            str[j++]=s[i];
        }
        for(int i=0;i<n;i++){
            s[i]=str[i];
        }
    }
}