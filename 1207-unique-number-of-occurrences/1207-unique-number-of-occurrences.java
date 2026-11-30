class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> mp=new HashMap<>();
        Set<Integer> st=new HashSet<>();
        for(int e:arr){
            mp.put(e,mp.getOrDefault(e,0)+1);
        }
        for(Integer e : mp.keySet()){
            if(st.contains(mp.get(e))){
                return false;
            }
            st.add(mp.get(e));
        }
        return true;

    }
}