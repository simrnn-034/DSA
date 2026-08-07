class Solution {
    public int findKthLargest(int[] nums, int k) {
        int count=1;
    PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
    for(int i=0;i<nums.length;i++){
        pq.add(nums[i]);
    }
    while(!pq.isEmpty()){
        int ans=pq.poll();
        if(count==k){
            return ans;
        }
        count++;
      
    }
    return -1;
    }
}