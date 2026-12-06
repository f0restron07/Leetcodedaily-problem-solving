class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n=pairs.length;
        Map<Integer,Deque<Integer>> a=new HashMap<>();
        Map<Integer,Integer> b=new HashMap<>();
        for(int i=0;i<n;i++){
            a.computeIfAbsent(pairs[i][0],c->new ArrayDeque<>()).push(pairs[i][1]);
            b.merge(pairs[i][0],1,Integer::sum);
            b.merge(pairs[i][1],-1,Integer::sum);
        }
        int d=pairs[0][0];
        for(int i:b.keySet()){
            if(b.get(i)==1){
                d=i;
            }
        }
        Deque<Integer> e=new ArrayDeque<>();
        List<Integer> f=new ArrayList<>();
        e.push(d);
        while(!e.isEmpty()){
            int g=e.peek();
            Deque<Integer> h=a.get(g);
            if(h!=null&&!h.isEmpty()){
                e.push(h.pop());
            }else{
                f.add(e.pop());
            }
        }
        int[][] l=new int[n][2];
        for(int i=0;i<n;i++){
            l[i][0]=f.get(n-i);
            l[i][1]=f.get(n-i-1);
        }
        return l;
    }
}