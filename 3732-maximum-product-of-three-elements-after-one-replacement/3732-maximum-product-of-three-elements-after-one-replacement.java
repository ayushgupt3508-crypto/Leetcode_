class Solution {
    public long maxProduct(int[] nums) {
        long num1 = 0, num2 = 0;
        for(int num : nums){
            long mod = Math.abs(num);
            if(mod > num1) { num2 = num1; num1 = mod; }
            else if(mod > num2) num2 = mod;
        }
        return num1 * num2 * 100000;
    }
}