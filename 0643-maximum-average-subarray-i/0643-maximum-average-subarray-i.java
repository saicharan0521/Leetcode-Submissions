class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max = (double)(-1e5);
        // System.out.println(max);
        int right = 0;
        int left = 0;
        int sum = 0;
        while(right<nums.length)
        {
            if(right-left+1<=k)
            {
                sum+=nums[right];
                right++;
            }
            else
            {
                max = Math.max(max,(double)sum/k);
                sum-=nums[left];
                left++;
            }
        }
        max = Math.max(max,(double)sum/k);

        return max;
    }
}