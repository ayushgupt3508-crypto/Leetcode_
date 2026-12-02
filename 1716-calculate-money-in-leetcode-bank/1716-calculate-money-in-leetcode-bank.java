class Solution {
    public int totalMoney(int n) {
        int res = 0, count = 1, money = 1;
        for(int i = 1; i <= n; i++){
            if(i % 7 == 1 && i != 1)    money = ++count;
            // System.out.printf("%d ", money);
            res += money++;
        }
        return res;
    }
}