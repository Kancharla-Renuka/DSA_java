public class ImplementTrie {
    static class Node{
        Node[] next=new Node[26];
        boolean end;
    }
    private final Node root=new Node();
    public void insert(String word){
        Node cur=root;
        for(char c:word.toCharArray()){
            int i=c-'a';
            if(cur.next[i]==null) cur.next[i]=new Node();
            cur=cur.next[i];
        }
        cur.end=true;
    }
    public boolean search(String word){
        Node n=node(word);
        return n!=null && n.end;
    }
    public boolean startsWith(String prefix){
        return node(prefix)!=null;
    }
    private Node node(String s){
        Node cur=root;
        for(char c:s.toCharArray()){
            int i=c-'a';
            if(cur.next[i]==null) return null;
            cur=cur.next[i];
        }
        return cur;
    }
}
