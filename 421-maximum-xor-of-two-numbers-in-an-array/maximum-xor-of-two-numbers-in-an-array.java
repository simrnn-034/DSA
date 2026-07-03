class Solution {
    public int findMaximumXOR(int[] nums) {
      Trie trie = new Trie();

        for (int num : nums) {
            trie.insert(num);
        }

        int max = 0;

        for (int num : nums) {
            max = Math.max(max, trie.getMax(num));
        }

        return max;
    }

  
        public class Node{
            Node [] children=new Node[2];
            
            public Node(){
                for(int i=0;i<2;i++){
                    children[i]=null;
                }
            }  
               public  Node get(int bit){
                return children[bit];
            }

            public boolean containsKey(int bit){
                return children[bit]!=null;
            }

            public void put(int bit,Node node){
                children[bit]=node;
            }         
        }

public class Trie{
      private Node root;

    public Trie() {
        root = new Node();
    }

    public void insert(int num) {
        Node node = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (!node.containsKey(bit)) {
                node.put(bit, new Node());
            }
            node = node.get(bit);
        }
    }

    public int getMax(int num) {
        Node node = root;
        int maxNum = 0;

        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;

            if (node.containsKey(1 - bit)) {
                maxNum |= (1 << i);
                node = node.get(1 - bit);
            } else {
                node = node.get(bit);
            }
        }
        return maxNum;
    }
      
}
}