class Solution {
    public int firstMissingPositive(int[] nums) {
        int[]missnums=Arrays.stream(nums).filter(n->n>0).toArray();
        Arrays.sort(missnums);
        int target =1;
        for(int n:missnums){
            if(n==target){target++;}else if(n>target)return target;
        }
        return target;
    }
}