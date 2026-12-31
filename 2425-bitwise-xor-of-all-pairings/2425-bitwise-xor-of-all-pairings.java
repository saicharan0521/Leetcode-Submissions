class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) 
    {
        int sum = 0;
        int i = 0;
        int j = 0;
        if(nums2.length%2==0&&nums1.length%2==0)
            return 0;
        else
        {
            while(i<nums1.length||j<nums2.length)
            {
                if(nums1.length%2!=0&&j<nums2.length)
                    sum^=nums2[j];
                if(nums2.length%2!=0&&i<nums1.length)
                    sum^=nums1[i];
                i++;
                j++;
            }
        }
        return sum;
    }
}