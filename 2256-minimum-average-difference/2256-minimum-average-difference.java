class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long sum =0;
        for(int num : nums){
            sum += num;
        }

        long ls = 0;
        long rs =0;
        long res = Long.MAX_VALUE;
        int idx = -1;
       

        for(int i =0; i< n;i++){
            ls += nums[i];
            rs = sum - ls;

            int n1 = i+1;
            int n2 = n - n1;
            

            long  leftAvg = ls / n1;
            long rightAvg = (i == n-1) ? 0 : rs/n2;
                
            long diff = Math.abs(leftAvg - rightAvg);

            if(res > diff){
                res = diff;
                idx = i;
            }
        }

        return idx;
    }
}