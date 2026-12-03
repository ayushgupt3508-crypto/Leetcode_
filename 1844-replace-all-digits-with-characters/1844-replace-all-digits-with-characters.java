class Solution {
    public String replaceDigits(String s) {
        StringBuilder ss = new StringBuilder(s);
        for(int i = 1; i < s.length(); i+=2){
            ss.setCharAt( i, (char) (ss.charAt(i-1) + (ss.charAt(i) - '0')) );
        }
        return ss.toString();
    }
}