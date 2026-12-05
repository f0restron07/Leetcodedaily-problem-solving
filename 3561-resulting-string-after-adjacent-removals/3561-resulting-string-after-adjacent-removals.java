class Solution {
    public String resultingString(String s) {
        StringBuilder a=new StringBuilder();
        for(char b:s.toCharArray()){
            int c=a.length();
            if(c>0){
                int d=Math.abs(a.charAt(c-1)-b);
                if(d==1||d==25){
                    a.setLength(c-1);
                    continue;
                }
            }
            a.append(b);
        }
        return a.toString();
    }
}