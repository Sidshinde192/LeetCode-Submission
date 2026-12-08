class Solution {
    public int singleNumber(int[] nums) {
        // Map<Integer, Integer> map = new HashMap<>();

        // for(int num : nums){
        //     map.put(num, map.getOrDefault(num,0) +1);
        // }


        // for(int i =0; i<nums.length;i++){
        //     if(map.get(nums[i]) == 1){
        //         return nums[i];
        //     }
        // }
        // return -1;

         int loner = 0;

        // Iterate over all bits
        for (int shift = 0; shift < 32; shift++) {
            int bitSum = 0;

            // For this bit, iterate over all integers
            for (int num : nums) {
                // Compute the bit of num, and add it to bitSum
                bitSum += (num >> shift) & 1;
            }

            // Compute the bit of loner and place it
            int lonerBit = bitSum % 3;
            loner = loner | (lonerBit << shift);
        }
        return loner;
    }
}