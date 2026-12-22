class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()) freq[ch - 'a']++;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int n : freq) if(n > 0) pq.offer(n);
        int res = 0;
        while(pq.size() - k > 0) res += pq.poll();
        return res;
    }
}