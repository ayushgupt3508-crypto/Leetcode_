class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length, len = s.length();
        if(words[0].equals(s)) return true;
        for(int i = 1; i < n; i++) { words[i] = words[i-1] + words[i]; if(words[i].equals(s)) return true; }
        return false;
    }
}