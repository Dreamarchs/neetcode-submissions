class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean duplicate = false;
        HashMap<Integer, Integer> countMap = new HashMap<>();
        Arrays.stream(nums).forEach(num -> {
            if (countMap.containsKey(num)) {
                countMap.put(num, countMap.get(num) + 1);
            }
            else {
                countMap.put(num, 1);
            }
        });
        System.out.println(countMap);
        for(int key : countMap.keySet()) {
            if (countMap.get(key) > 1) {
                duplicate = true;
            }
        }
        return duplicate;

    }
}