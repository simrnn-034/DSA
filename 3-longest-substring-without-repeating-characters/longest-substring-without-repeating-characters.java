class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0;
        int r=0;
        int curr=0;
        int max=0;
        char[]str=s.toCharArray();
        HashMap<Character,Integer> map=new HashMap<>();
        while(r<s.length()){
            if(map.containsKey(str[r])){
                map.put(str[l],map.get(str[l])-1);
                if(map.get(str[l])==0){
                    map.remove(str[l]);
                }
                l++;
            continue;
               
                
            }
             curr=r-l+1;
             max=Math.max(curr,max);
                map.put(str[r],map.getOrDefault(str[r],0)+1);
r++;
        }
        return max;
    }
}