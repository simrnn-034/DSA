class Solution {
    public int findKthPositive(int[] arr, int k) {
        HashSet<Integer> set=new  HashSet<>();
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        
        }
        int count=0;
        int max=Integer.MAX_VALUE;
        for(int i=1;i<max;i++){
                if(!set.contains(i)){
                    count++;
                    if(count==k){
                        return i;
                    }
                }
            
        }
        return 0;
    
    }
}