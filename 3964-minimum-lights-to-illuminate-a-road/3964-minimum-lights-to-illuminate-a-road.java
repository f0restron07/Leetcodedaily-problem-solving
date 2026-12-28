class Solution {
    public int minLights(int[] lights) {
        int n=lights.length,a=0,b=0;
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                lights[i]++;
            }
            a=Math.max(a-1,lights[i]);
            lights[i]=a;
        }
        a=0;
        for(int i=n-1;i>=0;i--){
            a=Math.max(a-1,lights[i]);
            if(a==0){
                b++;
                a=3;
            }
        }
        return b;
    }
}