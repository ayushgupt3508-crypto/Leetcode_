class Solution {
    public int minimumSwaps(int[] nums) {
        int zeroes = 0, n = nums.length, res = 0;
        for(int num : nums) if(num == 0) zeroes++;
        for(int i = n - 1; i >= n - zeroes; i--){
            if(nums[i] != 0) res++;
        }
        return res;
    }
}