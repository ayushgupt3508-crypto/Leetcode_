class Solution {
    public int countValidStrings(int n, int k) {
        long mod = 1000000007;
        long a = power(26, k, mod), b = power(25, n - k, mod);
        return (int) ((a * b) % mod);
    }
    private long power(long base, int exp, long mod ){
        long res = 1;
        while(exp > 0) {
            if(exp % 2 == 1) res = (res * base) % mod;
            base = (base * base) % mod;
            exp /= 2;
        }
        return res;
    }
}