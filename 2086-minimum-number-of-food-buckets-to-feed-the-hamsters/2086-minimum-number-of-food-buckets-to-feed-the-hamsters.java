class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int res = 0, n = arr.length;
        for(int i = 0; i < n ; i++){
            if(arr[i] == 'H'){
                if(i < n - 1 && arr[i+1] == '.'){
                    res++;
                    i += 2;
                }
                else if(i > 0 && arr[i-1] == '.') {
                    res++;
                }
                else return -1;
            }
        }
        return res;
    }
}