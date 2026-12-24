class Solution{
    public int bulbSwitch(int n){
        int a=0;
        for(int i=1;i<=n;i+=2){
            n-=i;
            a++;
        }
        return a;
    }
}