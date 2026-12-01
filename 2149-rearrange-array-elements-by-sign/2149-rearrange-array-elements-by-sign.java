class Solution
{
    public int[] rearrangeArray(int[] nums) 
    {
        int len = nums.length;
        int[] arr = new int[len];

        int p1 = 0;
        int p2 = 1;

        for(int i=0;i<len;i++)
        {
            if(nums[i]>0)
            {
                arr[p1] = nums[i];
                p1+=2;
            }
            else
            {
                arr[p2] = nums[i];
                p2+=2;
            }
        }

        return arr;
    }
}