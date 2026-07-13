class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans=new ArrayList<>();
        if(s.length()<p.length()){
            return new ArrayList<>();
        }
        int[] freqP=new int[26];
        int [] freqSliding=new int[26];

        for(int i=0;i<p.length();i++){
            freqP[p.charAt(i)-'a']++;
            freqSliding[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(freqP,freqSliding)){
            ans.add(0);
        }
        for(int i=p.length();i<s.length();i++){
            freqSliding[s.charAt(i)-'a']++;
            freqSliding[s.charAt(i-p.length())-'a']--;

            if(Arrays.equals(freqP,freqSliding)){
            ans.add(i-p.length()+1);
        }
        }
        return ans;
        
    }
}