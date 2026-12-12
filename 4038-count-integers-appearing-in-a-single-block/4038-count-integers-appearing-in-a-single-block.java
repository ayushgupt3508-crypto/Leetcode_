class Solution {
    public int countSpecialIntegers(int[] nums) {
        int special = 0, n = nums.length;
        int[] seen = new int[102];
        seen[nums[0]]++;
        for(int i = 1; i <= n; i++){
            int prev = nums[i - 1];
            int curr = i < n ? nums[i] : 101;
            if(curr != prev){
                if(seen[curr] > 0) seen[curr] = -101;
                seen[prev]++;
            }
        }
        for(int num : seen) if(num > 0) special++;
        return special;
    }
}