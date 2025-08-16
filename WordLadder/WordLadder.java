import java.util.*;
public class WordLadder {
    public int ladderLength(String begin,String end,List<String> wordList){
        Set<String> dict=new HashSet<>(wordList);
        if(!dict.contains(end)) return 0;
        Deque<String> q=new ArrayDeque<>();
        q.offer(begin);
        int steps=1;
        while(!q.isEmpty()){
            for(int sz=q.size(); sz>0; sz--){
                String w=q.poll();
                if(w.equals(end)) return steps;
                char[] arr=w.toCharArray();
                for(int i=0;i<arr.length;i++){
                    char old=arr[i];
                    for(char c='a'; c<='z'; c++){
                        if(c==old) continue;
                        arr[i]=c;
                        String nw=new String(arr);
                        if(dict.remove(nw)) q.offer(nw);
                    }
                    arr[i]=old;
                }
            }
            steps++;
        }
        return 0;
    }
}
