class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] isPrime=new boolean[right+1];
        for(int i=2;i<=right;i++){
            isPrime[i]=true;
        }

        for(int i=2;i*i<=right;i++){
            if(isPrime[i]){
                for(int j=i*i;j<=right;j+=i){
                    isPrime[j]=false;
                }
            }
        }

       int prev=-1;
       int []ans={-1,-1};
       int minDiff=Integer.MAX_VALUE;

       for(int i=left;i<=right;i++){
        if(i>=2 && isPrime[i]){
            if(prev!=-1 && i-prev<minDiff){
                minDiff=i-prev;
                ans[0]=prev;
                ans[1]=i;
            }
            prev=i;
        }
       }
       return ans;
    }
}