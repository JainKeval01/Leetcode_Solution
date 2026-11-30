class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> list=new ArrayList<>();
         List<Integer> first = new ArrayList<>();
        List<Integer> second = new ArrayList<>();
        Set<Integer> st=new HashSet<>();
        for(int e : nums2){
            st.add(e);
        }
        for(int e:nums1){
            if(!st.contains(e)&&!first.contains(e)){
                first.add(e);
            }
        }
        st.clear();
         for(int e : nums1){
            st.add(e);
        }
        for(int e:nums2){
            if(!st.contains(e)&&!second.contains(e)){
                second.add(e);
            }
        }
        list.add(first);
        list.add(second);
       return list; 
    }
}