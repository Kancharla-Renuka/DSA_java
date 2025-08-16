public class NumberOfIslands {
    public int numIslands(char[][] g){
        int R=g.length,C=g[0].length,ans=0;
        for(int i=0;i<R;i++) for(int j=0;j<C;j++) if(g[i][j]=='1'){ans++; dfs(g,i,j);}
        return ans;
    }
    private void dfs(char[][] g,int i,int j){
        if(i<0||j<0||i>=g.length||j>=g[0].length||g[i][j]!='1') return;
        g[i][j]='0';
        dfs(g,i+1,j); dfs(g,i-1,j); dfs(g,i,j+1); dfs(g,i,j-1);
    }
}
