class Solution {
    public int longestSubarray(int[] nums) 
    {
        int n = nums.length;
        int[] pre = new int[nums.length];
        int[] suf = new int[nums.length];
        pre[0] = 1;
        suf[n-1] = 1;
        for(int i=1;i<n;i++)
        {
            pre[i] = nums[i-1]<=nums[i]?pre[i-1]+1:1;
        }    
        for(int i=n-2;i>=0;i--)
        {
            suf[i] = nums[i]<=nums[i+1]?suf[i+1]+1:1;
        }    

        int max = 0;
        for(int i=0;i<n;i++)
        {
            int l = i== 0?0:pre[i-1];
            int r = i==n-1?0:suf[i+1];
            
            if(i==0||i==n-1||nums[i-1]<=nums[i+1])
            {
                max = Math.max(max,l+r+1);
            }
            else
            {
                max = Math.max(max,Math.max(l,r)+1);
            }
        }
        return max;
    }
}