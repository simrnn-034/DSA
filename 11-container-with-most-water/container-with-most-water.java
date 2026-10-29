class Solution {
    public int maxArea(int[] height) {
        int si=0;
        int ei=height.length-1;
        int res=0;
        while(si<ei){
          int amount=Math.min(height[si],height[ei])*(ei-si);
          res=Math.max(res,amount);
            if(height[si]<height[ei]){si++;}
            else{ei--;}
        }
        return res;
    }
}