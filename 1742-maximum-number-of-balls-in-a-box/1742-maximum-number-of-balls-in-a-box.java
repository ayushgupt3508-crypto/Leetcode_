class Solution {
    public int countBalls(int lowLimit, int highLimit) {
        Map<Integer, Integer> map = new HashMap<>();
        int max = 0;
        for(int i = lowLimit; i <= highLimit; i++){
            int sum = 0, temp = i;
            while(temp > 0){
                sum += temp % 10;
                temp /= 10;
            }
            map.put(sum, map.getOrDefault(sum,0) + 1);
            max = Math.max(max, map.get(sum));
        }
        return max;
    }
}