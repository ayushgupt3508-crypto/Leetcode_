class Solution {
    public int minOperations(List<Integer> nums, int k) {
        int[] collect = new int[k];
        int temp = k;
        for(int i = nums.size() - 1; i >= 0; i-- ){
            if(nums.get(i) <= k && collect[nums.get(i) - 1] == 0){
                collect[nums.get(i) - 1]++;
                temp--;
            }
            if(temp == 0) return nums.size() - i;
        }
        return nums.size();
    }
}