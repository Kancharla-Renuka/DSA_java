public class SetMatrixZeroes {
    public void setZeroes(int[][] m){
        int R=m.length,C=m[0].length;
        boolean zr=false, zc=false;
        for(int r=0;r<R;r++) if(m[r][0]==0) zc=true;
        for(int c=0;c<C;c++) if(m[0][c]==0) zr=true;
        for(int r=1;r<R;r++) for(int c=1;c<C;c++) if(m[r][c]==0){m[r][0]=0; m[0][c]=0;}
        for(int r=1;r<R;r++) if(m[r][0]==0) for(int c=1;c<C;c++) m[r][c]=0;
        for(int c=1;c<C;c++) if(m[0][c]==0) for(int r=1;r<R;r++) m[r][c]=0;
        if(zc) for(int r=0;r<R;r++) m[r][0]=0;
        if(zr) for(int c=0;c<C;c++) m[0][c]=0;
    }
}
