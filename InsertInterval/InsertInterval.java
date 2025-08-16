import java.util.*;
public class InsertInterval {
    public int[][] insert(int[][] intervals, int[] newI){
        List<int[]> res=new ArrayList<>();
        int i=0,n=intervals.length;
        while(i<n && intervals[i][1]<newI[0]) res.add(intervals[i++]);
        while(i<n && intervals[i][0]<=newI[1]){newI[0]=Math.min(newI[0],intervals[i][0]); newI[1]=Math.max(newI[1],intervals[i][1]); i++;}
        res.add(newI);
        while(i<n) res.add(intervals[i++]);
        return res.toArray(new int[0][]);
    }
}
