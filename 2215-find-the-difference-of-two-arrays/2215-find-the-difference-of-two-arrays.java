class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for (int e : nums1) {
            set1.add(e);
        }

        for (int e : nums2) {
            set2.add(e);
        }

        Set<Integer> first = new HashSet<>(set1);
        first.removeAll(set2);

        Set<Integer> second = new HashSet<>(set2);
        second.removeAll(set1);

        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>(first));
        result.add(new ArrayList<>(second));

        return result;
    }
}