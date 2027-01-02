class Solution {
    public int secondHighest(String s) {
        int a=0;
        for(int i=9;i>=0;i--){
            if(s.indexOf('0'+i)>=0){
                a++;
            }
            if(a==2){
                return i;
            }
        }
        return -1;
    }
}