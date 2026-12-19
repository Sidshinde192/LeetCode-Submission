class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = leftSearch(nums, target);
        int right = rightSearch(nums, target);

        return new int[]{left, right};

    }

    public int leftSearch(int [] nums, int target){
        int l = 0;
        int r = nums.length-1;
        int index = -1;

        while(l <= r){
            int mid = l + (r - l)/2;

            if(nums[mid] == target){
                index = mid;
                r = mid-1;
            }
            else if(nums[mid] > target){
                r = mid-1;
            }
            else{
                l = mid+1;
            }

        }

        return index;
    }

    public int rightSearch(int [] nums, int target){
        int l =0;
        int r = nums.length-1;

        int index = -1;


        while(l <= r){
            int mid = l + (r -l)/2;

            if(nums[mid] == target){
                index = mid;
                l = mid+1;
            }
            else if(nums[mid] > target){
                r = mid-1;
            }
            else{
                l = mid+1;
            }
        }

        return index;
    }
}