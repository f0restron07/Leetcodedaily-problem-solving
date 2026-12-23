class Solution{
    public long appealSum(String s){
        int n=s.length();
        int[] a=new int[26];
        long b=0;
        for(int i=0;i<n;i++){
            int c=s.charAt(i)-'a';
            b+=(long)(i+1-a[c])*(n-i);
            a[c]=i+1;
        }
        return b;
    }
}