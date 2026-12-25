class Solution {
    public int vowelConsonantScore(String s) {
        int c = 0, v = 0;
        String vowels = "aeiou";
        for(char ch : s.toCharArray()){
            if(vowels.indexOf(ch) != -1) v++;
            else if(Character.isLetter(ch)) c++;
        }
        return c > 0 ? (int) Math.floor(v / c) : 0;
    }
}