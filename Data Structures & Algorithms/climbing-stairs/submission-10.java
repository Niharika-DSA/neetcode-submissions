class Solution {
    public int climbStairs(int n) {
        if(n==1) return 1;
        int prev2=1;
        int prev1=2;
        for(int i=3;i<=n;i++)
        {
            int ways=prev2+prev1;
            prev2=prev1;
            prev1=ways;
        }
        return prev1;
    }
}
