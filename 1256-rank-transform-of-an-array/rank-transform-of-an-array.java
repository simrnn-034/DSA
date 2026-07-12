class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[]sorts=arr.clone();
        Arrays.sort(sorts);
       HashMap<Integer,Integer> map=new HashMap<>();
       int rank=1;
       for(int i=0;i<sorts.length;i++){
        if(!map.containsKey(sorts[i])){
            map.put(sorts[i],rank++);
        }
       }
       for(int i=0;i<arr.length;i++){
        arr[i]=map.get(arr[i]);
       }
       return arr;
    }
}