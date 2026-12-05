class Solution {
    public String resultingString(String s) {
        char[] st = new char[s.length()];
        int top = -1;
        st[++top] = s.charAt(0);
        for(int i = 1; i < s.length(); i++){
            int difference = (top >= 0) ? (Math.abs(st[top] - s.charAt(i)) % 25) : -1;
            if( difference == 1 || (difference == 0 && s.charAt(i) != st[top]) ){
                top--;
            }else st[++top] = s.charAt(i);
        }
        return (st == null) ? "" : new String(st, 0, top + 1);
    }
}