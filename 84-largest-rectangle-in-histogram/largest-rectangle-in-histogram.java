class Solution {
    public int largestRectangleArea(int[] heights) {
        //ethe appa stack ch indices store krwani hai not the values
        Stack <Integer> s=new Stack<>();
        int n=heights.length;
        int max=0;
        for(int i=0;i<=n;i++){
            int height=(i==n)?0:heights[i];
            while(!s.isEmpty() && height<=heights[s.peek()]){
                int ht=heights[s.pop()];
                int width=s.isEmpty()?i:i-s.peek()-1;
                max=Math.max(max,ht*width);
            }
            s.push(i);
        }
        return max;
    }
}