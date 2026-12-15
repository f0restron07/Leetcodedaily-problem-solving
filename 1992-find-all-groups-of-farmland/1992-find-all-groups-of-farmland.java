class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length,a=land[0].length;
        List<int[]> b=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<a;j++){
                if(land[i][j]==1&&(i==0||land[i-1][j]==0)&&(j==0||land[i][j-1]==0)){
                    int c=i,d=j;
                    while(c+1<n&&land[c+1][j]==1){c++;}
                    while(d+1<a&&land[i][d+1]==1){d++;}
                    b.add(new int[]{i,j,c,d});
                }
            }
        }
        return b.toArray(new int[0][]);
    }
}