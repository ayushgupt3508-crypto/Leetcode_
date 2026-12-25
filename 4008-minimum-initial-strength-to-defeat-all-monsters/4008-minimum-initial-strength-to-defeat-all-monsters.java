class Solution {
    public long minInitialStrength(int[] monsters, int[][] boosts) {
        int n = monsters.length;
        long[] diff = new long[n + 1];
        for(int[] b : boosts) {
            int l = b[0], r = b[1];
            long val = b[2];
            diff[l] += val;
            diff[r + 1] -= val;
        }
        long[] prefix = new long[n];
        long curr = 0;
        for(int i = 0; i < n; i++){
            curr += diff[i];
            prefix[i] = curr;
        }
        long minStr = 0;
        for(int i = n - 1; i >= 0; i--){
            if(minStr == 0) minStr = Math.max(0L, (long) monsters[i] - prefix[i]);
            else minStr += monsters[i];
        }
        return minStr;
    }
}