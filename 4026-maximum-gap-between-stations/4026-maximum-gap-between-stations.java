class Solution {
    public int maximumGap(String skill, String station) {
        String rev = new StringBuilder(station).reverse().toString();
        int n = skill.length(), m = station.length(), max = 0;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int last = -1;
        for(int i = 0; i < n; i++){
            prefix[i] = station.indexOf(skill.charAt(i), last + 1);
            last = prefix[i];
        }
        last = -1;
        for(int i = n - 1; i >= 0; i--){
            int temp = rev.indexOf(skill.charAt(i), last + 1);
            last = temp;
            suffix[i] = m - temp - 1;
        }
        for(int i = 1; i < n; i++){
            max = Math.max(max, suffix[i] - prefix[i-1]);
        }
        return max;
    }
}