class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        long[] a=new long[n+1];
        for(int i=0;i<n;i++){
            a[items[i][0]]++;
        }
        long[] b=new long[n+1];
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j+=i){
                b[i]+=a[j];
            }
        }
        Arrays.sort(items,(c,d)->Integer.compare(c[1],d[1]));
        long e=items[0][1];
        long f=0;
        long g=0;
        long h=budget/e;
        for(int i=0;i<n;i++){
            long l=Math.min(b[items[i][0]]-1,(budget-f)/items[i][1]);
            f+=l*items[i][1];
            g+=l;
            h=Math.max(h,2*g+(budget-f)/e);
            if(l<b[items[i][0]]-1){
                break;
            }
        }
        return (int)h;
    }
}