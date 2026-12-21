class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[]ans=new int[2*n];
        int n1=0,n2=n;
        for(int i=0;i<2*n;i++){
            if(i%2==0){
                ans[i]=nums[n1];
                n1++;
            }else{
                ans[i]=nums[n2];
                n2++;
            }
        }
        return ans;
    }
}