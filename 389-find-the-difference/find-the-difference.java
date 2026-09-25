class Solution {
    public char findTheDifference(String s, String t) {
        char c=0;
        for(char sh:s.toCharArray())c^=sh;
        for(char ch:t.toCharArray())c^=ch;
        return c;
    }
}