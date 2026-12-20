class Solution {
    public long extremumRatioSum(int[] nums)
    {
        long sum = 0;
        int j = 0;
        int i = 0;
        while(j<nums.length-1)
        {
            if(nums[j]==nums[j+1])
            {
                j++;
            }
            else
            {
                int n = j-i+1;
                long val = 1L*(n)*(n+1);
                sum+=val/2;
                j=j+1;
                i = j;
            }
        }
        int n = j-i+1;
        long val = 1L*(n)*(n+1);
        sum+=val/2;
        return sum;
    }
}