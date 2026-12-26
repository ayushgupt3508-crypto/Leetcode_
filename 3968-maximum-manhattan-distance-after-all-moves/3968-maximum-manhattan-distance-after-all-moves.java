class Solution {
    public int maxDistance(String moves) {
        int netH = 0, netV = 0, underscores = 0;
        for(char ch : moves.toCharArray()){
            switch(ch) {
                case 'U' -> { netV++; break; }
                case 'D' -> { netV--; break; }
                case 'R' -> { netH++; break; }
                case 'L' -> { netH--; break; }
                default -> underscores++;
            }
        }
        return underscores + (Math.abs(netH) + Math.abs(netV));
    }
}