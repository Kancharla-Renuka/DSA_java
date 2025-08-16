import java.util.*;
public class MergeIntervals {
    public int[][] merge(int[][] intervals){
        Arrays.sort(intervals,(x,y)->x[0]-y[0]);
        List<int[]> res=new ArrayList<>();
        int s=intervals[0][0], e=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int cs=intervals[i][0], ce=intervals[i][1];
            if(cs<=e) e=Math.max(e,ce); else {res.add(new int[]{s,e}); s=cs; e=ce;}
        }
        res.add(new int[]{s,e});
        return res.toArray(new int[0][]);
    }
}
