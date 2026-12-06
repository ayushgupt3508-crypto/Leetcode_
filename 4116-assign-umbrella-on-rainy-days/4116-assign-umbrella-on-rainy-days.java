class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length, alice = 0, bob = 0;
        String[] res = new String[n];
        for(int i = 0; i < n; i++){
            if(rain[i] == 1){
                if(i < n - 1 && rain[i+1] == 1){
                    if(bob < alice) { res[i] = "Bob"; bob++; }
                    else { res[i] = "Alice"; alice++; }
                }
                else { res[i] = "Bob"; bob++;}
            }
            else res[i] = "None";
        }
        return res;
    }
}