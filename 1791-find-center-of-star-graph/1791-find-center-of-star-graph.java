class Solution {
    public int findCenter(int[][] edges) {
        long n=edges.length+1,a=-n*(n+1)/2;
        for(int[] i:edges){
            a+=i[0]+i[1];
        }
        return (int)(a/(n-2));
    }
}