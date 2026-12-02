class Solution {
    public boolean checkOnesSegment(String s) {
        for(int i = 0; i < s.length(); i++){
            if(i > 0 && s.charAt(i) == '1' && s.charAt(i-1) == '0') return false;
        }
        return true;
    }
}