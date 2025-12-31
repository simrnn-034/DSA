class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int leftmax[]=new int[5000000];
        int rightmax[]=new int[5000000];
        for(int i=1;i<n;i++){
            leftmax[i]=Math.max(leftmax[i-1],height[i-1]);
        }
        for(int i=n-2;i>=0;i--){
            rightmax[i]=Math.max(rightmax[i+1],height[i+1]);
        }
        int water=0;
        for(int i=0;i<n;i++){
         int currwater=(Math.min(leftmax[i],rightmax[i])-height[i]);
         if(currwater>0) {
            water+=currwater;
         } 
        }
        return water;
    }
}