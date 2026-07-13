class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0){
            return 0;
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            int []hash=new int[255];
            for(int j=i;j<s.length();j++){
                    if(hash[(int)s.charAt(j)]==1){
                        break;
                    }
                    int len=j-i+1;
                    max=Math.max(max,len);
                    hash[(int)s.charAt(j)]=1;
            }
        }
        return max;
    }
}