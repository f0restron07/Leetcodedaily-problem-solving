class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count=new int[101];
        for(int x:bulbs){
            count[x]++;
        }
        List<Integer>a=new ArrayList<>();
        int i=1;
        while(i<=100){
            if((count[i]&1)==1){
                a.add(i);
            }
            i++;
        }
        return a;
    }
}