class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] str=s.toCharArray();
        int l=0;
        int j=0;
        int curr=0;
        int max=0;
        HashMap<Character,Integer> map=new HashMap<>();
       while(j<str.length){
        if(map.containsKey(str[j])){
            map.put(str[l],map.get(str[l])-1);
            if(map.get(str[l])<=0){
                map.remove(str[l]);
            }
            l++;
            continue;
        }
        curr=j-l+1;
        max=Math.max(max,curr);
        map.put(str[j],map.getOrDefault(str[j],0)+1);
        j++;
       }
       return max;

        }
}