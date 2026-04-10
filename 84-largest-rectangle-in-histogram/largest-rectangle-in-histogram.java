class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack <Integer> s=new Stack<>();
        // int area=0;
        int max=0;
        for(int i=0;i<=heights.length;i++){
                int height=(i==heights.length)?0:heights[i];
            while(!s.isEmpty() && height<heights[s.peek()]){
                int ht=heights[s.pop()];
                int width=s.isEmpty()?i:i-s.peek()-1;
                // area=height*width;
                max=Math.max(max,ht*width);
            }
            s.push(i);
        }
        return max;
    }
}