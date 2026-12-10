class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        int totalUnit = 0;
        while(mainTank != 0){
            if(mainTank - 5 >= 0){
                if(additionalTank >= 1){ mainTank++; additionalTank--; }
                totalUnit += 5;
                mainTank -= 5;
            }
            else {totalUnit += mainTank; mainTank = 0; }
        }
        return totalUnit * 10;
    }
}