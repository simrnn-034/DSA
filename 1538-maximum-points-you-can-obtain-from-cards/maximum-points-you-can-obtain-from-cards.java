class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int l=0;
        int r=k-1;
        int leftsum=0;
        int rightsum=0;
        int max=0;
        int rightidx=cardPoints.length-1;
        for(int i=0;i<k;i++){
            leftsum+=cardPoints[i];
            max=leftsum;
        }
        while(r>=0){
            leftsum-=cardPoints[r--];
            rightsum+=cardPoints[rightidx--];
            max=Math.max(max,leftsum+rightsum);
        }
        return max;
    }
}