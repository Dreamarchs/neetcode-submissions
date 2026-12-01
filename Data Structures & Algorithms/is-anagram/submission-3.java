class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        boolean anagram = true;
        HashMap<String, Integer> sMap = new HashMap<>();
        HashMap<String, Integer> tMap = new HashMap<>();
        String[] sArray = s.split("");
        String[] tArray = t.split("");
        Arrays.stream(sArray).forEach(character -> {
            if(sMap.containsKey(character)) {
                sMap.put(character, sMap.get(character) + 1);
            }
            else {
                sMap.put(character, 1);
            }
        });
        Arrays.stream(tArray).forEach(character -> {
            if(tMap.containsKey(character)) {
                tMap.put(character, tMap.get(character) + 1);
            }
            else {
                tMap.put(character, 1);
            }
        });
        for(String key : sMap.keySet()) {
            if (!sMap.get(key).equals(tMap.get(key))) {
                anagram = false;
            }
        }
        for(String key : tMap.keySet()) {
            if(!tMap.get(key).equals(sMap.get(key))) {
                anagram = false;
            }
        }
        return anagram;
    }
}
