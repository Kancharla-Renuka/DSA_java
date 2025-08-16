public class HouseRobberII {
    private int robLine(int[] a,int l,int r){
        int take=0, skip=0;
        for(int i=l;i<=r;i++){int ntake=skip+a[i]; skip=Math.max(skip,take); take=ntake;}
        return Math.max(take,skip);
    }
    public int rob(int[] nums){
        int n=nums.length;
        if(n==1) return nums[0];
        return Math.max(robLine(nums,0,n-2),robLine(nums,1,n-1));
    }
}
