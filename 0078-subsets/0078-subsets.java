class Solution {
    public void solve(int[] nums , List<List<Integer>> ans,List<Integer> temp,int i ){
        ans.add(new ArrayList<>(temp));
       for(int idx=i;idx<nums.length;idx++){
            temp.add(nums[idx]);
            solve(nums,ans,temp,idx+1);
            temp.remove(temp.size()-1);
       }
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        solve(nums,ans,temp,0);
        return ans;
    }
}