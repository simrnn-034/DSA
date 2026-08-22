class Solution {
    public boolean checkDivisibility(int n) {
        int sum=sum(n);
        int product=product(n);
        int ans=sum+product;
        if(n%ans==0){
            return true;
        }
        return false;
    }
    public int sum(int n){
        int s=0;
        while(n>0){
            int dig=n%10;
            s+=dig;
            n/=10;
        }
        return s;
    }
    public int product(int n){
        int p=1;
        while(n>0){
            int dig=n%10;
            p*=dig;
            n/=10;
        }
        return p;
    }
}