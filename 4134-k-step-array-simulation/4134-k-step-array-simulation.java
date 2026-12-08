class Solution {
    public int[] simulateArray(int[] nums, int k) 
    {
        int n = nums.length;
        int update[] = new int[n];
        update = nums.clone();
        boolean flag1 = false;
        boolean flag2 = false;
        while(k-->0)
        {
            for(int i=0;i<n;i++)
            {
                flag1 = false;
                flag2 = false;
                if(i>0&&nums[i]>nums[i-1])
                {
                    flag1 = true;
                }
                if(i<n-1&&nums[i]<=nums[i+1])
                {
                    flag2 = true;
                }
                if(flag1)
                {
                    update[i]++;
                }
                if(flag2)
                {
                    update[i]--;
                }
            }
            nums =  update.clone();
        }
        return update;
    }
}