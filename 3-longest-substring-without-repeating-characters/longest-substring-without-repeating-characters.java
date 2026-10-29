class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[]str=s.toCharArray();
        int l=0;
        int max=0;
        int curr=0;
        int r=0;
        HashMap<Character,Integer> map=new HashMap<>();
        while(r<str.length){
            if(map.containsKey(str[r])){
                map.put(str[l],map.get(str[l])-1);
                if(map.get(str[l])<1){
                    map.remove(str[l]);
                }
                    l++;
                    continue;
            }
            map.put(str[r],map.getOrDefault(str[r],0)+1);
            
            max=Math.max(max,r-l+1);
            r++;
        }
        return max;
    }
}