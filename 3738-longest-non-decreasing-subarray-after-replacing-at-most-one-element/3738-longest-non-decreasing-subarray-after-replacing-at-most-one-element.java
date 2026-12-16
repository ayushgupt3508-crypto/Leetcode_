class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if(n <= 2) return n;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 1;
        suffix[n-1] = 1;
        int currPre = prefix[0], currSuf = suffix[n-1];
        int preMax = 1, sufMax = 1;
        for(int i = 1; i < n; i++){
            if(nums[i] >= nums[i-1]) currPre++;
            else currPre = 1;
            prefix[i] = currPre;
            preMax = Math.max(preMax, prefix[i]);
        }
        for(int i = n - 2; i >= 0; i--){
            if(nums[i] <= nums[i+1]) currSuf++;
            else currSuf = 1;
            suffix[i] = currSuf;
            sufMax = Math.max(sufMax, suffix[i]);
        }
        int max = Math.max(preMax, sufMax);
        for(int i = 0; i < n; i++){
            int possibleSum = 0;
            if(i == 0) possibleSum = suffix[i+1] + 1;
            else if(i == n - 1) possibleSum = prefix[i-1] + 1;
            else{
                if(nums[i-1] <= nums[i+1]) possibleSum = prefix[i-1] + suffix[i+1] + 1;
                else possibleSum = Math.max(prefix[i-1] + 1, suffix[i+1] + 1);
            }
            max = Math.max(max, possibleSum);
        }
        return max;
    }
}