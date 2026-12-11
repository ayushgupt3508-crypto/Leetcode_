class Solution {
    public int countDominantElements(int[] nums) {
        int dominant = 0, n = nums.length;
        if(n == 1) return 1;
        for(int i = 0; i < n; i++){
            if(i == 0 && i + 1 < n && nums[i] >= nums[i+1]) dominant++; 
            else if(i > 0 && i < n - 1){
                if(nums[i] * 2 >= nums[i-1] + nums[i+1]) dominant++;
            }
            else if(i == n - 1 && i - 1 >= 0 && nums[i] >= nums[i-1]) dominant++;
        }
        return dominant;
    }
}