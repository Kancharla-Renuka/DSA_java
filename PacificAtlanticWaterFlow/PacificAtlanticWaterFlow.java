import java.util.*;
public class PacificAtlanticWaterFlow {
    public List<List<Integer>> pacificAtlantic(int[][] h){
        int R=h.length,C=h[0].length;
        boolean[][] p=new boolean[R][C], a=new boolean[R][C];
        for(int i=0;i<R;i++){dfs(h,p,i,0,Integer.MIN_VALUE); dfs(h,a,i,C-1,Integer.MIN_VALUE);}
        for(int j=0;j<C;j++){dfs(h,p,0,j,Integer.MIN_VALUE); dfs(h,a,R-1,j,Integer.MIN_VALUE);}
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<R;i++) for(int j=0;j<C;j++) if(p[i][j]&&a[i][j]) res.add(Arrays.asList(i,j));
        return res;
    }
    private void dfs(int[][] h,boolean[][] vis,int i,int j,int prev){
        if(i<0||j<0||i>=h.length||j>=h[0].length||vis[i][j]||h[i][j]<prev) return;
        vis[i][j]=true;
        int v=h[i][j];
        dfs(h,vis,i+1,j,v); dfs(h,vis,i-1,j,v); dfs(h,vis,i,j+1,v); dfs(h,vis,i,j-1,v);
    }
}
