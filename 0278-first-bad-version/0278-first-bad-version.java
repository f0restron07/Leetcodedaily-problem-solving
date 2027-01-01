public class Solution extends VersionControl{
    public int firstBadVersion(int n){
        int a=1;
        while(n>1){
            int b=n/2;
            if(!isBadVersion(a+b-1)){
                a+=b;
            }
            n-=b;
        }
        return a;
    }
}