class Solution {
    public int gcdOfOddEvenSums(int n) {
        int oddsum=0;
        int evensum=0;
        for(int i=1;i<=2*n;i++){
            if(i%2==0){
                evensum+=i;
            }
            else if(i%2!=0){
                oddsum+=i;
            }
        }
        int ans=gcd(oddsum,evensum);
        return ans;
    }
    public int gcd(int a,int b){
            if(b==0){
                return a;
            }
            return gcd(b,a%b);
    }
}