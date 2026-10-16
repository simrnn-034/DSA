class Solution {
    public boolean isAnagram(String s, String t) {
        char[]str=s.toCharArray();
        char[]tr=t.toCharArray();
        Arrays.sort(str);
        Arrays.sort(tr);
        if(str.length!=tr.length){
            return false;
        }
        for(int i=0;i<str.length;i++){
            if(str[i]!=tr[i])return false;
        }
        return true;
    }
}