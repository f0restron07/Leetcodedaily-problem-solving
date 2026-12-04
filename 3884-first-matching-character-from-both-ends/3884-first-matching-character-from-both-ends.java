class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        String a=new StringBuilder(s).reverse().toString();
        for(int i=0;i<n;i++){
            if(s.charAt(i)==a.charAt(i)){
                return i;
            }
        }
        return -1;
    }
}