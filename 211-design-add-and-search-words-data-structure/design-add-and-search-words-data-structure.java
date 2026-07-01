public class WordDictionary {
        public  class Node{
            Node [] children=new Node[26];
            boolean eow=false;

            public Node(){
                for(int i=0;i<26;i++){
                    children[i]=null;
                }
            }
        }
    private Node root;
    public WordDictionary() {
        root=new Node();
    }
    
    public void addWord(String word) {
        Node curr=root;
        for(int i=0;i<word.length();i++){
            int idx=word.charAt(i)-'a';
            if(curr.children[idx]==null){
                curr.children[idx]=new Node();
            }
            curr=curr.children[idx];
        }
        curr.eow=true;
    }
    
    public boolean search(String word) {
    return helper(word, 0, root);
}

private boolean helper(String word, int index, Node curr) {
    // Reached the end of the word
    if (index == word.length()) {
        return curr.eow;
    }

    char ch = word.charAt(index);

    // Wildcard '.'
    if (ch == '.') {
        for (int i = 0; i < 26; i++) {
            if (curr.children[i] != null) {
                if (helper(word, index + 1, curr.children[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    // Normal character
    int idx = ch - 'a';

    if (curr.children[idx] == null) {
        return false;
    }

    return helper(word, index + 1, curr.children[idx]);
}
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */