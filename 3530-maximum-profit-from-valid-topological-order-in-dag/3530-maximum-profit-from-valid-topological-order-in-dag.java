class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] a=new int[(int)Math.pow(2,n)],b=new int[n];
        for(int i=0;i<a.length;i++){
            if(i>0&&a[i]==0){
                continue;
            }
            int c=a[i];
            for(int j=0,k=i;j<n;j++,k/=2){
                b[j]=k%2;
                if(b[j]==0){
                    c+=score[j];
                }
            }
            for(int[] j:edges){
                if(b[j[0]]!=1){
                    b[j[1]]=2;
                }
            }
            for(int j=0,k=1;j<n;j++,k*=2){
                if(b[j]==0){
                    a[i+k]=Math.max(a[i+k],c);
                }
            }
        }
        return a[a.length-1];
    }
}