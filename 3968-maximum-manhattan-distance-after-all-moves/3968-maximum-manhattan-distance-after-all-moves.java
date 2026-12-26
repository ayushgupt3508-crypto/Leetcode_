class Solution {
    public int maxDistance(String moves) {
        int netH = 0, netV = 0, underscores = 0;
        for(char ch : moves.toCharArray()){
            switch(ch) {
                case 'U' -> netV++;
                case 'D' -> netV--;
                case 'R' -> netH++;
                case 'L' -> netH--;
                default -> underscores++;
            }
        }
        return underscores + (Math.abs(netH) + Math.abs(netV));
    }
}