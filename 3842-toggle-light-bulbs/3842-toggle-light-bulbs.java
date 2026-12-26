class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Boolean> bulbsIndication = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for(int bulb : bulbs) {
            if(bulbsIndication.containsKey(bulb)) {
                if(bulbsIndication.get(bulb) == Boolean.TRUE) {
                    bulbsIndication.put(bulb, Boolean.FALSE);
                } else {
                    bulbsIndication.put(bulb, Boolean.TRUE);
                }
            } else{
                bulbsIndication.put(bulb, Boolean.TRUE);
            }
        }

        for(int key : bulbsIndication.keySet()) {
            if(bulbsIndication.get(key) == Boolean.TRUE) {
                result.add(key);
            }
        }

        Collections.sort(result);

        return result;
    }
}