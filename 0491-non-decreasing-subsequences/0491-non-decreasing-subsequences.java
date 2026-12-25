class Solution {
    public void solve(int[] nums,int idx,List<List<Integer>> ans,List<Integer> temp){
        if(temp.size()>=2){
            ans.add(new ArrayList<>(temp));
        }
        Set<Integer> st=new HashSet<>();
        for(int i=idx;i<nums.length;i++){
            if(!temp.isEmpty()&&temp.getLast()>nums[i])continue;
            if(st.contains(nums[i]))continue;
            st.add(nums[i]);
            temp.add(nums[i]);
            solve(nums,i+1,ans,temp);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        solve(nums,0,ans,temp);
        return ans;
    }
}