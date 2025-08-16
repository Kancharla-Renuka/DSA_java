import java.util.*;
public class KthLargestElement {
    public int findKthLargest(int[] nums, int k){
        int l=0,r=nums.length-1,target=nums.length-k;
        while(true){
            int p=partition(nums,l,r);
            if(p==target) return nums[p];
            if(p<target) l=p+1; else r=p-1;
        }
    }
    private int partition(int[] a,int l,int r){
        int pivot=a[r], i=l;
        for(int j=l;j<r;j++) if(a[j]<=pivot){int t=a[i];a[i]=a[j];a[j]=t;i++;}
        int t=a[i];a[i]=a[r];a[r]=t;
        return i;
    }
}
