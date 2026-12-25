class Solution {
    public void solve(int[] nums,List<List<Integer>> ans,List<Integer> temp,int idx){
        ans.add(new ArrayList<>(temp));
        Set<Integer> st=new HashSet<>();
        for(int i=idx;i<nums.length;i++){
            if(st.contains(nums[i]))continue;
            st.add(nums[i]);
            temp.add(nums[i]);
            solve(nums,ans,temp,i+1);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        solve(nums,ans,temp,0);
        return ans;
    }
}