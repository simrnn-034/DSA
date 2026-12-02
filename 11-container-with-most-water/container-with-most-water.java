class Solution {
    public int maxArea(int[] height) {
     int si=0;
     int ei=height.length-1;
     int ans=0;
     while(si<ei){
        int amount=Math.min(height[si],height[ei])*(ei-si);
        ans=Math.max(ans,amount);
        if(height[si]<height[ei]){
            si++;
        }
        else{
            ei--;
        }
     }  
     return ans; 
    }
}