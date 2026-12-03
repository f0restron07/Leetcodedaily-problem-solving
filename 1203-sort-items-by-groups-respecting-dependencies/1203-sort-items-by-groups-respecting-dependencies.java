class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i=0;i<n;i++){
            if(group[i]<0){
                group[i]=m++;
            }
        }
        List<Integer>[] a=new List[n],b=new List[m];
        int[] c=new int[n],d=new int[m];
        for(int i=0;i<n;i++){
            a[i]=new ArrayList<>();
        }
        for(int i=0;i<m;i++){
            b[i]=new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            for(int j:beforeItems.get(i)){
                a[j].add(i);
                c[i]++;
                if(group[j]!=group[i]){
                    b[group[j]].add(group[i]);
                    d[group[i]]++;
                }
            }
        }
        int[] e=f(a,c),g=f(b,d);
        if(e.length<n||g.length<m){
            return new int[0];
        }
        List<Integer>[] h=new List[m];
        for(int i=0;i<m;i++){
            h[i]=new ArrayList<>();
        }
        for(int i:e){
            h[group[i]].add(i);
        }
        int[] l=new int[n];
        int o=0;
        for(int i:g){
            for(int j:h[i]){
                l[o++]=j;
            }
        }
        return l;
    }
    int[] f(List<Integer>[] p,int[] q){
        int[] r=new int[q.length];
        int s=0,t=0;
        for(int i=0;i<q.length;i++){
            if(q[i]==0){
                r[t++]=i;
            }
        }
        while(s<t){
            for(int j:p[r[s++]]){
                if(--q[j]==0){
                    r[t++]=j;
                }
            }
        }
        return Arrays.copyOf(r,t);
    }
}