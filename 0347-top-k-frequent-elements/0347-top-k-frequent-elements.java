class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         int n = nums.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> bucket = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            bucket.add(new ArrayList<>());
        }

        for (int element : map.keySet()) {
            int freq = map.get(element);

            bucket.get(freq).add(element);
        }

        int[] result = new int[k];
        int index = 0;

        for (int i = n; i >= 0; i--) {

            for (int element : bucket.get(i)) {
                result[index++] = element;

                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}