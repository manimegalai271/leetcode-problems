class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1)
        {
            return nums[0];
        }
        int prev1 = 0;
        int prev2 = 0;
        for(int i = 0;i < nums.length - 1;i++)
        {
            int temp = prev1;
            prev1 = Math.max(prev1,prev2 + nums[i]);
            prev2 = temp;
        }
        int p1 = 0;
        int p2 = 0;
        for(int i = 1;i < nums.length;i++)
        {
            int t = p1;
            p1 = Math.max(p1,p2 + nums[i]);
            p2 = t;
        }
        return Math.max(prev1,p1);
    }
}