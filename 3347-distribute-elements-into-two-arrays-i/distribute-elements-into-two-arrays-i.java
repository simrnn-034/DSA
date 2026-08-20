class Solution {
    public int[] resultArray(int[] nums) {
 List<Integer> list1=new ArrayList<>();
 List<Integer> list2=new ArrayList<>();
 list1.add(nums[0]);
 list2.add(nums[1]);
 for(int i=2;i<nums.length;i++){
    int last1=list1.get(list1.size()-1);
    int last2=list2.get(list2.size()-1);
    if(last1>last2){
        list1.add(nums[i]);
    }
    else{
        list2.add(nums[i]);
    }
 }
 int []res=new int[nums.length];
int idx=0;
for(int x:list1){
    res[idx++]=x;
}
for(int y:list2){
    res[idx++]=y;
}
return res;

    }
}