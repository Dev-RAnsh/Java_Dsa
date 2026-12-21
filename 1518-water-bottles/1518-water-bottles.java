class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
         int full = numBottles;
        int empty =0;
        int total = numBottles;
        while(full > 0){
            empty += full;
            full = empty / numExchange;
            empty = empty % numExchange;
            total += full;
        }
        return total;
    }
}