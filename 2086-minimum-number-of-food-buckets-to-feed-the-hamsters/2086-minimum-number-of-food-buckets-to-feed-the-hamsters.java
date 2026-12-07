class Solution {
    public int minimumBuckets(String hamsters) {
        if(("H"+hamsters+"H").contains("HHH")) {
            return -1;
        }
        String a=hamsters.replace("H.H","#");
        return a.length()-a.replace("H","").replace("#","").length();
    }
}