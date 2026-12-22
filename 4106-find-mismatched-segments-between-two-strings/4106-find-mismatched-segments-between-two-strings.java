class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> res = new ArrayList<>();
        int n = s1.length();
        for(int i = 0; i < n; i++){
            if(s1.charAt(i) != s2.charAt(i)){
                int left = i;
                while( i < n && s1.charAt(i) != s2.charAt(i)) { i++; }
                List<String> ans = new ArrayList<>();
                ans.add(s1.substring(left,i));
                ans.add(s2.substring(left,i));
                res.add(ans);
            }
        }
        return res;
    }
}