class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] a=new boolean[128][128];
        for(int i=0;i<mappings.length;i++){
            a[mappings[i][0]][mappings[i][1]]=true;
        }
        int n=s.length(),b=sub.length();
        for(int i=0;i+b<=n;i++){
            int j=0;
            while(j<b&&(s.charAt(i+j)==sub.charAt(j)||a[sub.charAt(j)][s.charAt(i+j)])){
                j++;
            }
            if(j==b){
                return true;
            }
        }
        return false;
    }
}