class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();

        dfs(0, target, ans, temp, candidates);

        return ans;
    }

    public void dfs(int idx, int target, List<List<Integer>> ans, List<Integer> temp, int [] candidates){
        if(idx == candidates.length){
            if(target == 0){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }

        if(candidates[idx] <= target){
            temp.add(candidates[idx]);
            dfs(idx, target - candidates[idx], ans, temp, candidates);
            temp.remove(temp.size() - 1);
        }

        dfs(idx+1, target, ans, temp, candidates);
    }
}