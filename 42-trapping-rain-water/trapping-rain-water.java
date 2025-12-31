class Solution {
    public int trap(int[] height) {
        int l=0;
        int r=height.length-1;
        int lmax=0;
        int rmax=0;
        int units=0;
        while(l<r){
            if(height[l]<height[r]){
                lmax=Math.max(lmax,height[l]);
                units+=lmax-height[l];
                l++;

            }
            else{
                rmax=Math.max(rmax,height[r]);
                units+=rmax-height[r];
                r--;
            }

        }
        return units;

    }
}