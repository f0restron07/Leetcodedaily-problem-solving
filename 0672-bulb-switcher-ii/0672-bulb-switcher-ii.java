class Solution {
    public int flipLights(int n, int presses) {
        int a=Math.min(n,3);
        return Math.min(1+a*presses,(int)Math.pow(2,a));
    }
}