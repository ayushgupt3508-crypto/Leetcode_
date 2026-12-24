class Solution {
    public int[] rearrangeArray(int[] nums) {
        int occurences = nums.length;
        int[] count = new int[101];
        int[] ans = new int[occurences];
        int temp = 0;
        for(int n : nums) count[n]++;
        while(occurences > 0) {
            for(int i = 0; i < 101; i++){
                if(count[i] > 0) { ans[temp++] = i; occurences--; count[i]--; }
            }
        }
        return ans;
    }
}