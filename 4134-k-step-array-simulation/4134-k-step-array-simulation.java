class Solution {
    public int[] simulateArray(int[] nums, int k) {
        if(k == 0){
            return nums;
        }
        int [] updated = new int[nums.length];

        for(int i =0; i< nums.length;i++){
            updated[i] = nums[i];
        }

        while(k > 0){
            for(int i =0; i< nums.length;i++){
                if(i > 0){
                    if(nums[i] > nums[i-1]){
                        updated[i]++;
                    }
                }
                if(i < nums.length - 1){
                    if(nums[i] <= nums[i+1]){
                        updated[i]--;
                    }
                }
            }

            for(int i =0; i< nums.length;i++){
                nums[i] = updated[i];
            }
            k--;
        }

        return nums;
    }
}