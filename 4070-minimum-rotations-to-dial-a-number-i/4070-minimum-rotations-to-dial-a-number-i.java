class Solution {
    public int minRotations(String s) {
        int res = 0, curr = 0;
        for(char ch : s.toCharArray()){
            int digit = ch - '0';
            int d = Math.abs(digit - curr);
            res += Math.min(d, 10 - d);
            curr = digit;
        }
        return res;
    }
}