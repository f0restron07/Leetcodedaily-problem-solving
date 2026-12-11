class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length(),a=t.length();
        int[] b=new int[n+1];
        b[n]=a;
        for(int i=n-1,j=a-1;i>=0;i--){
            while(j>=0&&t.charAt(j)!=s.charAt(i)){j--;}
            b[i]=j;
            if(j>=0){j--;}
        }
        int c=0;
        for(int i=0;i<n;i++){
            if(c<b[i+1]){return true;}
            while(c<a&&t.charAt(c)!=s.charAt(i)){c++;}
            if(c==a){return false;}
            c++;
        }
        return true;
    }
}