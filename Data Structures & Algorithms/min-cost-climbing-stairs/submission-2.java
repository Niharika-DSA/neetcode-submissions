class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int prev1=0;
        int prev2=0;
        for(int c:cost)
        {
            int minCost=c+Math.min(prev2,prev1);
            prev2=prev1;
            prev1=minCost;
        }
        return Math.min(prev2,prev1);
    }
}
