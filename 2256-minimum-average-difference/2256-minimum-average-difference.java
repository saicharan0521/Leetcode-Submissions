class Solution {
    public int minimumAverageDifference(int[] nums) 
    {
        long tot = 0;
        int indx = -1;
        long sum = 0;
        double min = Double.MAX_VALUE;
        int n = nums.length;
        for(int x:nums)
            tot+=x;
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
            tot-=nums[i];
            double val;
            if(n-i-1>0)
            {
                val = (double)Math.abs((sum/(i+1))-(tot/(n-i-1)));
            }
            else
            {
                val = (double)sum/n;
            }
            if(min>val)
            {
                min = val;
                indx = i;
            }
        }    
        return indx;
    }
}