class Solution {
    public int minDeletion(String s, int k) {
        int[] a=new int[26];
        for(char i:s.toCharArray()){
            a[i-'a']++;
        }
        Arrays.sort(a);
        int b=0;
        for(int i=0;i<26-k;i++){
            b+=a[i];
        }
        return b;
    }
}