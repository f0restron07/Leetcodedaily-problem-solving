class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]<1){
                nums[i]=Math.abs(nums[i]);
            }
        }
        int max=0,secondmax=0;
        for(int i=0;i<nums.length;i++){
           if(nums[i]>max){
            secondmax=max;
            max=nums[i];
            
           }else if(nums[i]>secondmax){
            secondmax=nums[i];
           }
        }
        return (long)max*secondmax*100000;

    }
}