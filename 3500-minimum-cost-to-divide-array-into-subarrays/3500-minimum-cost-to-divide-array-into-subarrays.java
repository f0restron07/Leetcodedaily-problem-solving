class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] a=new long[n+1],b=new long[n+1],c=new long[n+1];
        for(int i=0;i<n;i++){
            a[i+1]=a[i]+nums[i];
            b[i+1]=b[i]+cost[i];
        }
        for(int i=n-1;i>=0;i--){
            c[i]=Long.MAX_VALUE;
            for(int j=i+1;j<=n;j++){
                c[i]=Math.min(c[i],c[j]+a[j]*(b[j]-b[i]));
            }
            c[i]+=k*(b[n]-b[i]);
        }
        return c[0];
    }
}