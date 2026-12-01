class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long d=lcm(a,b),e=lcm(b,c),f=lcm(a,c),g=lcm(d,c);
        long h=1,l=Math.min(2000000000L,(long)n*Math.min(a,Math.min(b,c)));
        while(h<l){
            long m=(h+l)/2;
            long o=m/a+m/b+m/c-m/d-m/e-m/f+m/g;
            if(o>=n){
                l=m;
            }else{
                h=m+1;
            }
        }
        return (int)h;
    }
    long lcm(long p,long q){
        return p/gcd(p,q)*q;
    }
    long gcd(long p,long q){
        return q==0?p:gcd(q,p%q);
    }
}

