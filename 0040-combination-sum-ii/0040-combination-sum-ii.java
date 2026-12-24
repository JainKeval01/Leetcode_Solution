class Solution {

    public void solve(int[] candidates, int target, int index,List<List<Integer>> ans,List<Integer> temp) {
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }

        if(index == candidates.length || target < 0){
            return;
        }

        temp.add(candidates[index]);
        solve(candidates, target-candidates[index], index+1, ans, temp);
        temp.remove(temp.size()-1);
        while(index+1 < candidates.length &&
              candidates[index] == candidates[index+1]){
            index++;
        }
        solve(candidates, target, index+1, ans, temp);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve(candidates, target, 0, ans, temp);
        return ans;
    }
}