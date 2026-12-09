class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n1 = s.length(), n2 = sub.length();
        Map<Character, Set<Character>> multiMap = new HashMap<>();
        for (char[] row : mappings) {
            multiMap.computeIfAbsent(row[0], k -> new HashSet<>()).add(row[1]);
        }

        for (int i = 0; i <= n1 - n2; i++) {
            boolean matched = true;
            for (int j = 0; j < n2; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                if (subChar != sChar) {
                    if (!multiMap.containsKey(subChar) || !multiMap.get(subChar).contains(sChar)) {
                        matched = false;
                        break;
                    }
                }
            }
            if (matched) return true;
        }
        return false;
    }
}
