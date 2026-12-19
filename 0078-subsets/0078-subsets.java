class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;

        List<List<Integer>> ans = new ArrayList<>();

        if(n==0){
            return ans;
        }


        solve(0, ans, nums, new ArrayList<>());

        return ans;


        
    }

    public void solve(int start, List<List<Integer>> ans, int [] nums, List<Integer> temp){
        ans.add(new ArrayList<>(temp));

        for(int i = start;i< nums.length;i++){
            temp.add(nums[i]);
            solve(i+1, ans, nums, temp);
            temp.remove(temp.size() - 1);
        }
    }
}