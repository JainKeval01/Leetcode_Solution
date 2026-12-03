class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    Map<String,List<String>> mp=new HashMap<>();
    List<List<String>> ans = new ArrayList<>();
    for(String s : strs) {

        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        String key = new String(arr);
        mp.computeIfAbsent(key,k->new ArrayList()).add(s);
    }
     for(List<String> value : mp.values()) {
            ans.add(value);
        }

        return ans;
    }
}