class Solution {
    public int rob(int[] nums) {
        int prev2=0;
        int prev1=0;
        for(int n:nums)
        {
            int maxMoney=Math.max((n+prev2),prev1);
            prev2=prev1;
            prev1=maxMoney;
        }
        return prev1;
    }
}
