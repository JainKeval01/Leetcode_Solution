class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for (int e : nums) {
            mp.put(e, mp.getOrDefault(e, 0) + 1);
        }
        mp.forEach((key, value) -> {
            if (value > (nums.length / 3)) {
                list.add(key);
            }
        });
        return list;

    }
}