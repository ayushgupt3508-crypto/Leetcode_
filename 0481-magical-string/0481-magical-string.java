class Solution {
    public int magicalString(int n) {
        StringBuilder s = new StringBuilder("122");
        int res = 0, index = 2;
        while(s.length() < n)
            s.append((index % 2 == 0 ? "1" : "2").repeat(s.charAt(index++) - '0'));
        for(int i = 0; i < n; i++) 
            if(s.charAt(i) == '1') res++;
        return res;
    }
}