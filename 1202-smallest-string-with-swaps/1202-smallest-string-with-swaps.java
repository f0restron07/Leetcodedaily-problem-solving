class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=i;
        }
        for(int i=0;i<pairs.size();i++){
            a[find(a,pairs.get(i).get(0))]=find(a,pairs.get(i).get(1));
        }
        int[][] b=new int[n][26];
        for(int i=0;i<n;i++){
            b[find(a,i)][s.charAt(i)-'a']++;
        }
        char[] c=new char[n];
        for(int i=0;i<n;i++){
            int[] d=b[find(a,i)];
            int j=0;
            while(d[j]==0){
                j++;
            }
            d[j]--;
            c[i]=(char)('a'+j);
        }
        return new String(c);
    }
    int find(int[] a,int b){
        while(a[b]!=b){
            a[b]=a[a[b]];
            b=a[b];
        }
        return b;
    }
}