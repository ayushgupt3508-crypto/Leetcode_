class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int res = 0;
        int[] count = new int[26];
        for(char ch : word.toCharArray()) count[ch - 'a']++;
        for(int i = 0; i < chars.length(); i++) {
            res += Math.min(limits[i], count[chars.charAt(i) - 'a']);
        }
        return res;
    }
}