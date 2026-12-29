class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t > 0) {
            t -= x < 70 ? fastRate : slowRate;
            if(t < 0) break;
            x++;
        }
        return x > 100 ? 100 : x;
    }
}