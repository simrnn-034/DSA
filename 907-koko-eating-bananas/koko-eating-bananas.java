class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            max=Math.max(max,piles[i]);
        }
        int low=1;
        int high=max;
        int ans=max;
        while(low<=high){
            int mid=(low+high)/2;
            long hrs=calculate(piles,mid);
            if(hrs<=h){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
          
        }
          return ans;
    }
    public long calculate(int []piles,int speed){
        long totalhrs=0;
        for(int i=0;i<piles.length;i++){
        totalhrs+=(int)Math.ceil((double)piles[i]/speed);
        }
        return totalhrs;
    }
}