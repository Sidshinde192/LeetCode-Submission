class Solution {

    public void swap(int [] nums, int num1, int num2){
        int temp = nums[num1];
        nums[num1] = nums[num2];
        nums[num2] = temp;

    }

    public int partition_algo(int [] nums, int L, int R){
        int p = L;
        int i = L+1;
        int j = R;

        while(i <= j){

            if(nums[i] < nums[p] && nums[j] > nums[p]){
                swap(nums, i, j);
                i++;
                j--;
            }

            if(nums[i] >= nums[p]){
                i++;
            }

            if(nums[j] <= nums[p]){
                j--;
            }
        }

        swap(nums, L, j);

        return j;

    }
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;

        int L =0;
        int R = nums.length-1;

        int piviot = 0;


        while(true){
            piviot = partition_algo(nums, L, R);

            if(piviot == k -1){
                break;
            } 
            else if(piviot > k - 1){
                R = piviot - 1;
            }
            else{
                L = piviot + 1;
                
            }
        }

        return nums[piviot];
    }
}