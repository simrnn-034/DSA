class Solution {
    public long sumAndMultiply(int n) {
        long sum=0;
        long num=0;
        while(n>0){
            long  digit=n%10;
            sum+=digit;
            if(digit!=0){
            num=num*10+digit;
            }
            n/=10;
        }
        long num1=0;
        while(num>0){
            long digit=num%10;
            num1=num1*10+digit;
            num/=10;
        }
        return num1*sum;
        

    }

}