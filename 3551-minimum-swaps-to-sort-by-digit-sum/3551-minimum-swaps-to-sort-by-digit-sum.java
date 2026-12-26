class Solution {
    public int getDigitSum(int n){
        int sum =0;

        while(n > 0){
            sum += n % 10;
            n = n / 10;
        }

        return sum;
    }
    public int minSwaps(int[] nums) {
        int n = nums.length;

        Integer[] afterSorted = new Integer[n];

        for(int i =0; i< n;i++){
            afterSorted[i] = nums[i];
        }

        Arrays.sort(afterSorted, (a, b) -> {
           int sum1 = getDigitSum(a);
           int sum2 = getDigitSum(b);

           if(sum1 != sum2){
             return Integer.compare(sum1, sum2);
           }

           return Integer.compare(a, b);
        });

        Map<Integer, Integer> map = new HashMap<>();

        for(int i =0; i< n;i++){
            map.put(nums[i], i);
        }

        int swap =0;

        for(int i =0; i< n;i++){
            int expectedValue = afterSorted[i];
            int currVal = nums[i];

            if(expectedValue == currVal){
                continue;
            }

            int idx = map.get(expectedValue);

            nums[i] = expectedValue;
            nums[idx] = currVal;

            map.put(expectedValue, i);
            map.put(currVal, idx);
            swap++;
        }

        return swap;
    }
}