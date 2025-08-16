import java.util.*;
public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs){
        Map<String,List<String>> map=new HashMap<>();
        for(String s:strs){
            int[] f=new int[26];
            for(char c:s.toCharArray()) f[c-'a']++;
            StringBuilder key=new StringBuilder();
            for(int x:f){key.append('#').append(x);}
            map.computeIfAbsent(key.toString(),k->new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
