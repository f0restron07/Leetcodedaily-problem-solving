class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=i;
        }
        boolean[] b=new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
            int c=a[requests[i][0]],d=a[requests[i][1]];
            boolean e=true;
            for(int[] j:restrictions){
                int f=a[j[0]],g=a[j[1]];
                if((f==c&&g==d)||(f==d&&g==c)){
                    e=false;
                    break;
                }
            }
            if(e){
                for(int k=0;k<n;k++){
                    if(a[k]==d){
                        a[k]=c;
                    }
                }
            }
            b[i]=e;
        }
        return b;
    }
}