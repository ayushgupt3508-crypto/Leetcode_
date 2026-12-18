class Solution {
    public int calculateScore(int a, int b) {
        int score = 0, s1 = 0, s2 = 0;
        while(a > 0) { a &= (a - 1); s1++; }
        while(b > 0) { b &= (b - 1); s2++; }
        return s1 >= s2 ? s1 * s2 : s2 / s1;
    }
}