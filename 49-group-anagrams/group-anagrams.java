class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      HashMap<String,ArrayList<String>> map=new HashMap<>();
      for(int i=0;i<strs.length;i++){
        char [] arr=strs[i].toCharArray();
        Arrays.sort(arr);
        String str=new String(arr);
        if(map.containsKey(str)){
            map.get(str).add(strs[i]);
        }
        else{
            ArrayList<String> list=new ArrayList<>();
            list.add(strs[i]);
            map.put(str,list);
        }
      }
      return new ArrayList<>(map.values());
    }
    
}