class Solution {
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, target);
    }

    int quickSelect(int[] nums, int low, int high, int target) {
        int pivot = partition(nums, low, high);
        if (pivot == target) {
            return nums[pivot];
        } else if (pivot < target) {
            return quickSelect(nums, pivot + 1, high, target);
        }
        return quickSelect(nums, low, pivot - 1, target);

    }

    public int partition(int[] nums, int low, int high) {

        int pivot = nums[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (nums[j] < pivot) {
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        int temp = nums[i + 1];
        nums[i + 1] = nums[high];
        nums[high] = temp;

        return i + 1;
    }
}