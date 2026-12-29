class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        for(int i = 0; i < k; i++){
            int[] updated = Arrays.copyOf(nums, n);
            for(int j = 0; j < n; j++){
                if(j > 0 && nums[j] > nums[j-1]) updated[j]++;
                if(j < n - 1 && nums[j] <= nums[j+1]) updated[j]--;
            }
            nums = updated;
        }
        return nums;
    }
}