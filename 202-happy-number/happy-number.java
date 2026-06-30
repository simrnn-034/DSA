class Solution {
    public boolean isHappy(int n) {
       
    Set<Integer> set = new HashSet<>();
      boolean flag = false;
      while(set.add(n)){
          n = getSum(n);
          if(n==1){
              flag = true;
              break;
          }
      }
      return flag;
  }
    static int getSum(int n){
        int sum = 0;
        while(n!=0){
            int digit = n % 10;
            sum +=  (int)Math.pow(digit,2);
            n = n / 10;
        }
        return sum;
    }
    }
