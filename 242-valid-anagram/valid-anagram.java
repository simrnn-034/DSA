class Solution {
    public boolean isAnagram(String x, String y) {
        char[]s=x.toCharArray();
        char[] t=y.toCharArray();
        if(s.length!=t.length){
            return false;
        }
        Arrays.sort(s);
        Arrays.sort(t);
        for(int i=0;i<s.length;i++){
            if(s[i]!=t[i]){
                return false;
            }
        }
        return true;
    }
}