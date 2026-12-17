class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int[] a=new int[n];
        int[] b=new int[n];
        a[0]=1;
        a[1]=2;
        for(int i=2;i<n;i++){
            if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
                a[i]=a[i-1]+1;
            }else{
                a[i]=2;
            }
        }
        b[n-1]=1;
        b[n-2]=2;
        for(int i=n-3;i>=0;i--){
            if(nums[i+1]-nums[i]==nums[i+2]-nums[i+1]){
                b[i]=b[i+1]+1;
            }else{
                b[i]=2;
            }
        }
        int c=0;
        for(int i=0;i<n;i++){
            c=Math.max(c,Math.min(n,a[i]+1));
        }
        for(int i=1;i<n-1;i++){
            int d=nums[i+1]-nums[i-1];
            if(d%2!=0){
                continue;
            }
            int e=d/2;
            int f=1;
            if(i>=2&&nums[i-1]-nums[i-2]==e){
                f=a[i-1];
            }
            int g=1;
            if(i<=n-3&&nums[i+2]-nums[i+1]==e){
                g=b[i+1];
            }
            c=Math.max(c,f+1+g);
        }
        return c;
    }
}