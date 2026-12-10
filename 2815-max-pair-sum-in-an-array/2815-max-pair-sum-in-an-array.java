class Solution {
    public int maxSum(int[] nums) {
        Map<Integer, int[]> map = new HashMap<>();
        for(int num : nums){
            int temp = num, maxDigit = 0;
            while(temp > 0){ maxDigit = Math.max(temp % 10, maxDigit); temp /= 10; }
            if(!map.containsKey(maxDigit)){
                map.put(maxDigit, new int[] {num,0});
            }else { 
                int num1 = map.get(maxDigit)[0];
                int num2 = map.get(maxDigit)[1];
                if(num > num1) { int change = num1; num1 = num; num2 = change; }
                else if(num > num2) num2 = num;
                map.put(maxDigit, new int[]{num1, num2}); 
            }
        }
        int maxSum = -1;
        for(Map.Entry<Integer, int[]> entry : map.entrySet()){
            int[] pair = entry.getValue();
            if(pair[0] != 0 && pair[1] != 0)
                maxSum = Math.max(maxSum, pair[0] + pair[1]);
        }
        return maxSum;
    }
}