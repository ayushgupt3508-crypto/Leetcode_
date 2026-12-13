class Solution {
    public long countPairs(int[] nums, int d) {
        long n = nums.length, res = 0;
        if(n == 1) return res;
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            int sum = 0, temp = nums[i];
            while(temp > 0){ sum += temp % 10; temp /= 10; }
            temp = sum;
            map.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        for(Map.Entry<Integer, List<Integer>> entry : map.entrySet()){
            List<Integer> pairs = entry.getValue();
            int size = pairs.size(), j = 0;
            long valid = 0;
            if(size == 1) continue;
            for(int i = 0; i < size; i++){
                if(j <= i) j = i + 1;
                while(j < size && (long) (pairs.get(j) - pairs.get(i)) < d) j++;
                valid += (size - j);
            }
            res += valid;
        }
        return res;
    }
}