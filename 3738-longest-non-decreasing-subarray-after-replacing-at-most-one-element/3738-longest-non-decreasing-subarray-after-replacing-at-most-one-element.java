class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] a=new int[n],b=new int[n];
        for(int i=0;i<n;i++){
            a[i]=i>0&&nums[i-1]<=nums[i]?a[i-1]+1:1;
        }
        for(int i=n-1;i>=0;i--){
            b[i]=i<n-1&&nums[i]<=nums[i+1]?b[i+1]+1:1;
        }
        int c=1;
        for(int i=0;i<n;i++){
            int d=1;
            if(i>0){
                d=Math.max(d,a[i-1]+1);
            }
            if(i<n-1){
                d=Math.max(d,b[i+1]+1);
            }
            if(i>0&&i<n-1&&nums[i-1]<=nums[i+1]){
                d=Math.max(d,a[i-1]+1+b[i+1]);
            }
            c=Math.max(c,d);
        }
        return c;
    }
}