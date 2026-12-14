class Solution {
    public int findMirrorException(int[] nums) {
        int[] seen = new int[101];
        for(int num : nums) seen[num]++;
        for(int num : nums){
            int reverse = 0;
            if(num < 10) reverse = num;
            else if(num == 100) reverse = 1;
            else reverse = ((num % 10) * 10) + (num / 10);
            if(seen[reverse] == 0) return num;
        }
        return -1;
    }
}