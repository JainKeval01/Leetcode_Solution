class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> st = new HashSet<>();
        int length = 0;
        int left = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            while(st.contains(ch)) {
                st.remove(s.charAt(left));
                left++;
            }

            st.add(ch);
            length = Math.max(length, st.size());
        }

        return length;
    }
}