class Solution {
    public int countPyramids(int[][] grid) {
        int[][] a=new int[grid.length][];
        for(int i=0;i<grid.length;i++){
            a[i]=grid[grid.length-1-i];
        }
        return f(grid)+f(a);
    }
    int f(int[][] b){
        int n=b[0].length,c=0;
        int[] d=b[b.length-1].clone();
        for(int i=b.length-2;i>=0;i--){
            int[] e=new int[n];
            for(int j=0;j<n;j++){
                if(b[i][j]==1&&j>0&&j<n-1){
                    e[j]=Math.min(d[j],Math.min(d[j-1],d[j+1]))+1;
                    c+=e[j]-1;
                }else{
                    e[j]=b[i][j];
                }
            }
            d=e;
        }
        return c;
    }
}