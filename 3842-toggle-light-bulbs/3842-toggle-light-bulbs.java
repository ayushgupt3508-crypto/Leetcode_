class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] seen = new int[101];
        for(int n : bulbs) seen[n]++;
        
        List<Integer> res = new ArrayList<>();
        for(int i = 1; i < 101; i++)
            if(seen[i] % 2 == 1) res.add(i);

        return res;
    }
}