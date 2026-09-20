class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0;
        int r=0;
        int count=0;
        int max=0;
        HashMap<Character,Integer> map=new HashMap<>();
        while(r<s.length()){
            char ch=s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);
           
            while(map.get(ch)>1){
                char st=s.charAt(l);
                map.put(st,map.get(st)-1);
                l++;
            }
           
            max=Math.max(max,r-l+1);
             r++;
        }
        return max;
    }
}