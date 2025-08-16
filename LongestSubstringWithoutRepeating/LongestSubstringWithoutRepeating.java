import java.util.*;
public class LongestSubstringWithoutRepeating {
    public int lengthOfLongestSubstring(String s){
        int[] last=new int[128];
        Arrays.fill(last,-1);
        int ans=0, start=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(last[c]>=start) start=last[c]+1;
            last[c]=i;
            ans=Math.max(ans,i-start+1);
        }
        return ans;
    }
}
