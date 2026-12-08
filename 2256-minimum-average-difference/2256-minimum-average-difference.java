class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length,index = 0;
        long  minDiff = Integer.MAX_VALUE, prefixSum = 0, suffixSum = 0;
        
        // long[] prefix = new long[n];
        // prefix[0] = nums[0];
        // long[] suffix = new long[n];
        // suffix[n-1] = nums[n-1];
        // for(int i = 1; i < n; i++) {prefix[i] = nums[i] + prefix[i-1];}
        // for(int i = n - 2; i >= 0; i--) {suffix[i] = nums[i+1] + suffix[i+1]; }
        // for(int i = n - 2; i >= 0; i--) {suffix[i] = nums[i] + suffix[i+1]; }

        for(int num : nums) suffixSum += num;

        for(int i = 0; i < n; i++){
            prefixSum += nums[i];
            suffixSum -= nums[i];
            long a = prefixSum / (i + 1);
            long b = (i == n - 1) ? 0 : (suffixSum) / (n - i - 1);
            long avgDiff = Math.abs( a - b );
            System.out.printf("%d ", avgDiff);
            if(avgDiff < minDiff){
                minDiff = avgDiff;
                index = i;
            }  
        }
        return index;
    }
}