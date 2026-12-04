class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap();
        int sum = 0;
        int count = 0;
        mp.put(0,1);
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int remaning = sum - k;
            if (mp.containsKey(remaning)) {
                count += mp.get(remaning);
            }
            mp.put(sum, mp.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}