class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> a=new TreeSet<>();
        for(int i:bulbs){
            if(!a.add(i)){
                a.remove(i);
            }
        }
        return new ArrayList<>(a);
    }
}