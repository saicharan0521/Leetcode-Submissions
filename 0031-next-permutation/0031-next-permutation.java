class Solution {

    void reverse(int[] nums,int left)
    {
        int right = nums.length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
    public void nextPermutation(int[] nums) 
    {
        int pi = -1;
        int next = -1;
        int n = nums.length;
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i+1]>nums[i])
            {
                pi = i;
                break;
            }
        }
        // System.out.println(pi+" ");
        if(pi!=-1)
        {
            for(int i=pi+1;i<nums.length;i++)
            {
                if(nums[pi]<nums[i]&&(next==-1||nums[next]>=nums[i]))
                    next = i;
            }
            // System.out.println(next+" ");
            if(next!=-1)
            {
                int temp = nums[pi];
                nums[pi] = nums[next];
                nums[next] = temp;
            }
        }

        if(pi==-1)
        {
            reverse(nums,0);
        }
        else
            reverse(nums,pi+1);

    }
}