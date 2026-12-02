class Solution {
    private record Key(int a, int b){}
    public int maxEqualAdjacentPairs(int[] nums) {
        int count =0;
        Map<Key, Integer> map = new HashMap<>();

        for(int i = 1; i< nums.length;i++){
            if(nums[i] == nums[i-1]){
                count++;
            }
            else{
                Key key;
                if(nums[i] < nums[i-1]){
                    key = new Key(nums[i], nums[i-1]);
                }
                else{
                    key = new Key(nums[i-1], nums[i]);
                }

                map.put(key, map.getOrDefault(key, 0) + 1);
            }
        }

        int best =0;

        for(Integer val : map.values()){
            best = Math.max(best, val);
        }
        return count + best;
    }
}