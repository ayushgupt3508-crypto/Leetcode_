class Solution {
    public int minMergedInteger(int[] nums) {
        int res = Integer.MAX_VALUE, n = nums.length;
        for(int i = 0; i < n; i += 2){
            int temp = digits(nums[i+1]);
            res = (int) Math.min(res, (nums[i] * Math.pow(10, temp)) + nums[i+1]);
        }
        return res;
    }
    private int digits(int num) {
        if(num == 0) return 1;
        return (int) Math.floor(Math.log10(num)) + 1;
    }
}