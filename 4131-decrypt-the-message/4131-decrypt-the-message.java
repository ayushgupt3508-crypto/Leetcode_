class Solution {
    public String decryptMessage(String s) {
        String[] tokens = s.split("\\s+");
        StringBuilder res = new StringBuilder();
        for(String ss : tokens){
            int hashIdx = ss.indexOf('#');
            String word = ss.substring(0, hashIdx);
            int n = Integer.parseInt(ss.substring(hashIdx + 1)) % 26;
            StringBuilder temp = new StringBuilder();
            for(char ch : ss.toCharArray()){
                if(ch == '#') break;
                char toAdd = (char) ('a' + (ch - 'a' - n + 26) % 26);
                temp.append(toAdd);
            }
            temp.append(" ");
            res.append(temp.toString());
        }
        res.deleteCharAt(res.length() - 1);
        return res.toString();
    }
}