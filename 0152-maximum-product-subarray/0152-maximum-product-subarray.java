class Solution {
    public int maxProduct(int[] nums) {

        int max = nums[0];
        int min = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int num = nums[i];

            int tempMax = Math.max(num,
                    Math.max(max * num, min * num));

            min = Math.min(num,
                    Math.min(max * num, min * num));

            max = tempMax;

            result = Math.max(result, max);
        }

        return result;
    }
}