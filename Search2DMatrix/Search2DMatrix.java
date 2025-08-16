public class Search2DMatrix {
    public boolean searchMatrix(int[][] m, int target){
        int R=m.length,C=m[0].length;
        int l=0,r=R*C-1;
        while(l<=r){
            int mid=(l+r)/2;
            int val=m[mid/C][mid%C];
            if(val==target) return true;
            if(val<target) l=mid+1; else r=mid-1;
        }
        return false;
    }
}
