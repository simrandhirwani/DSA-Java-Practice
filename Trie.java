public class Trie {
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false; //end of word
        int freq;

        public Node(){
            for(int i = 0;i<26;i++){
                children[i]= null;
            }
            freq = 1;
        }
    }

    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;
        for(int level = 0;level<word.length();level++){
            int idx = word.charAt(level)-'a';
            if(curr.children[idx]==null){
                curr.children[idx]= new Node();
            }else{
             curr.children[idx].freq++;
            }
        curr = curr.children[idx];
    }
    } //0(l) - length of word


    //starts with problem


    public static boolean search(String key){
         Node curr = root;
        for(int level = 0;level<key.length();level++){
            int idx = key.charAt(level)-'a';
            if(curr.children[idx]==null){
              return false;
            }
            curr = curr.children[idx];
        }

         return curr.eow== true;
    }

    public static boolean wordbreak(String key){
        if(key.length()==0){
            return true;
        }
        for(int i = 0;i<=key.length();i++){
            if(search(key.substring(0,i)) &&
              wordbreak(key.substring(i))){
                return true;
            }
        }
        return false;
    }
    //prefix sum question
    //1 create a trie 
    
    public static void main(String[] args) {
        //retrieval trees or prefix tree
        //K-ary trees similar to Bi-nary trees

        String words[] = {"the","a","there","their","any","thee"};
        for(int i = 0;i<words.length;i++){
            insert(words[i]);
        }

        //array of words
        String arr[]={"i","like","samsung","sam","mobile","ice"};
        for(int i = 0;i<arr.length;i++){
           
            insert(arr[i]);
        }
        String key = "ilikesamsung";

    }
}
