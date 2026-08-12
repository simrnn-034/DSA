class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        Arrays.sort(capacity);
        int count =0;
        int total=0;
        for(int ele:apple){
            total+=ele;
        }
        for(int i=capacity.length-1;i>=0;i--){
            total=total-capacity[i];
            count++;
            if(total<=0){
                break;
            }
        }
        return count;
    }
}