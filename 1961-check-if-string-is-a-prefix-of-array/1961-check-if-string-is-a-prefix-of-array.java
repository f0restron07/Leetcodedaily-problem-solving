class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int a=0;
        for(String b:words){
            if(!s.startsWith(b,a)){
                return false;
            }
            a+=b.length();
            if(a==s.length()){
                return true;
            }
        }
        return false;
    }
}