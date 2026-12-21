class Solution {
    boolean[][][] a=new boolean[41][41][2000];
    public boolean possiblyEquals(String s1, String s2) {
        return f(s1,s2,0,0,0);
    }
    boolean f(String s1,String s2,int b,int c,int d){
        if(b==s1.length()&&c==s2.length()){
            return d==0;
        }
        if(a[b][c][d+1000]){
            return false;
        }
        a[b][c][d+1000]=true;
        if(b<s1.length()&&Character.isDigit(s1.charAt(b))){
            for(int i=b,k=0;i<s1.length()&&Character.isDigit(s1.charAt(i));i++){
                k=k*10+s1.charAt(i)-'0';
                if(f(s1,s2,i+1,c,d+k)){
                    return true;
                }
            }
        }else if(c<s2.length()&&Character.isDigit(s2.charAt(c))){
            for(int i=c,k=0;i<s2.length()&&Character.isDigit(s2.charAt(i));i++){
                k=k*10+s2.charAt(i)-'0';
                if(f(s1,s2,b,i+1,d-k)){
                    return true;
                }
            }
        }else if(d>0){
            return c<s2.length()&&f(s1,s2,b,c+1,d-1);
        }else if(d<0){
            return b<s1.length()&&f(s1,s2,b+1,c,d+1);
        }else if(b<s1.length()&&c<s2.length()&&s1.charAt(b)==s2.charAt(c)){
            return f(s1,s2,b+1,c+1,0);
        }
        return false;
    }
}