class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length,a=0;
        long b=0,c=0,d=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            b+=nums[i];
        }
        for(int i=0;i<n;i++){
            c+=nums[i];
            long e=Math.abs(c/(i+1)-(i==n-1?0:(b-c)/(n-i-1)));
            if(e<d){
                d=e;
                a=i;
            }
        }
        return a;
    }
}