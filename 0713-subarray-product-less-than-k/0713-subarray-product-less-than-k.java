class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) 
    {
        int left = 0;
        int cnt = 0;
        int prod = 1;
        for(int right=0;right<nums.length;right++)
        {
            prod = prod*nums[right];
            while(left<=right&&prod>=k)
            {
                prod = prod/nums[left];
                left++;
            }
            cnt += right-left+1;
        }    
        return cnt;
    }
}