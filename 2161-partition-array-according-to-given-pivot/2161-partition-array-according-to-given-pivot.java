class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> smaller = new ArrayList<>();
        ArrayList<Integer> greater = new ArrayList<>();
        int countP = 0;
        for(int n : nums){
            if(n < pivot) smaller.add(n);
            else if(n > pivot) greater.add(n);
            else countP++;
        }
        int n = nums.length, i = 0;
        for(int num : smaller) nums[i++] = num;
        for(int j = 0; j < countP; j++) nums[i++] = pivot;
        for(int num : greater) nums[i++] = num;
        return nums;
    }
}