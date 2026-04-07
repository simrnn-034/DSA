class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length==0 || strs==null){
            return "";
        }
        return commonprefix(strs,1,strs[0]);
    }
    public String commonprefix(String []strs,int index,String first){
        if(index==strs.length){
            return first;
        }
        int j=0;
        String next=strs[index];
        while(j<next.length() && j<first.length() && first.charAt(j)==next.charAt(j)){
            j++;
        }
        String newprefix=first.substring(0,j);
        if(newprefix.length()==0){
            return "";
        }
        return commonprefix(strs,index+1,newprefix);
    }
}