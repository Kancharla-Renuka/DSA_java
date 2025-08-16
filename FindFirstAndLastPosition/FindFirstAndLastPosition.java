public class FindFirstAndLastPosition {
    private int bound(int[] a,int t,boolean first){
        int l=0,r=a.length-1,ans=-1;
        while(l<=r){
            int m=(l+r)/2;
            if(a[m]>=t){r=m-1;} else l=m+1;
            if(a[m]==t){ans=m; if(first) r=m-1; else l=m+1;}
        }
        return ans;
    }
    public int[] searchRange(int[] a,int t){return new int[]{bound(a,t,true),bound(a,t,false)};}
}
