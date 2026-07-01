public class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        for(String word:dictionary ){
            insert(word);
        }
        StringBuilder sb=new StringBuilder();
        String [] input=sentence.split(" ");
        for(String i:input){
    
                sb.append(search(i));
                sb.append(" ");
        }
        return sb.toString().trim();
    }


   public class Node{
    Node []children=new Node[26];
    boolean eow=false;

    Node(){
        for(int i=0;i<26;i++){
            children[i]=null;
        }
    }
    
   }
   public Node root=new Node();

   public void insert(String word){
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

   public String search(String word){
    Node curr=root;
    int j=0;
    for(int i=0;i<word.length();i++){
        int idx=word.charAt(i)-'a';
        j++;
        if(curr.children[idx]==null){
            return word;
        }
        else if(curr.children[idx].eow){
            return word.substring(0,j);
        }
        else{
            curr=curr.children[idx];
        }
    }
return word;
   }

}