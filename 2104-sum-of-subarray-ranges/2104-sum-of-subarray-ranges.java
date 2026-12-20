class Solution {
    public long subArrayRanges(int[] nums) {
        return sum(nums,1)+sum(nums,-1);
    }
    long sum(int[] nums,int a){
        int n=nums.length;
        int[] b=new int[n+1];
        int c=-1;
        long d=0;
        for(int i=0;i<=n;i++){
            while(c>=0&&(i==n||a*nums[b[c]]<=a*nums[i])){
                int e=b[c--];
                int f=c>=0?b[c]:-1;
                d+=(long)a*nums[e]*(e-f)*(i-e);
            }
            b[++c]=i;
        }
        return d;
    }
}