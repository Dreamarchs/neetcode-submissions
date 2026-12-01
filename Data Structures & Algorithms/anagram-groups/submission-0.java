class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //check if the length is the same 
        //then check the characters
        //can sort if we want to
        //already a string array so create an new array
        Map<String, List<String>> res = new HashMap<>();
        for (String s : strs) {
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String sortedS = new String(charArray);
            res.putIfAbsent(sortedS, new ArrayList<>());
            res.get(sortedS).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
