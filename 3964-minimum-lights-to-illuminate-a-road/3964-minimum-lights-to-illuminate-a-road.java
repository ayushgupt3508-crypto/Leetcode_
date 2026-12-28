class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] glow = new boolean[n];
        int toGlow = 0;
        for(int i = n-1; i >= 0; i--){
            int v = lights[i];
            if(v > 0) { toGlow = Math.max(toGlow, v+1); }
            if(toGlow > 0) { glow[i] = true; toGlow--; }
        }
        toGlow = 0;
        for(int i = 0; i < n; i++){
            int v = lights[i];
            if(v > 0) { toGlow = Math.max(toGlow, v+1); }
            if(toGlow > 0) { glow[i] = true; toGlow--; }
        }
        int res = 0;
        for(int i = 0; i < n; i++){
            if(!glow[i]) { res++; i += 2; }
        }
        return res;
    }
}