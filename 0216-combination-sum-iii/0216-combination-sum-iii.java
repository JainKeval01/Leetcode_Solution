class Solution {

    public void solve(int k, int index, int n,List<List<Integer>> ans,List<Integer> temp) {
        if (k == 0 && n == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (k == 0 || n <= 0) {
            return;
        }

        for (int i = index; i <= 9; i++) {
            temp.add(i);
            solve(k - 1, i + 1, n - i, ans, temp);
            temp.remove(temp.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        solve(k, 1, n, ans, temp);
        return ans;
    }
}