class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> switchOn=new ArrayList<>();
        for(int bulb: bulbs){
            if(switchOn.contains(bulb)){
                switchOn.remove(Integer.valueOf(bulb));
            }
            else{
                switchOn.add(bulb);
            }
        }
        Collections.sort(switchOn);
        return switchOn;
    }
}