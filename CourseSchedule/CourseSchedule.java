import java.util.*;
public class CourseSchedule {
    public boolean canFinish(int n,int[][] pre){
        List<List<Integer>> g=new ArrayList<>();
        for(int i=0;i<n;i++) g.add(new ArrayList<>());
        int[] indeg=new int[n];
        for(int[] p:pre){g.get(p[1]).add(p[0]); indeg[p[0]]++;}
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<n;i++) if(indeg[i]==0) q.offer(i);
        int cnt=0;
        while(!q.isEmpty()){
            int u=q.poll(); cnt++;
            for(int v:g.get(u)) if(--indeg[v]==0) q.offer(v);
        }
        return cnt==n;
    }
}
