class Solution 
{
    public void merge(int[] nums1, int m, int[] nums2, int n) 
    {
        if(nums1.length==0||n==0)
            return;
        int p1 = m-1;
        int p2 = nums2.length-1;
        int k = m+n-1;
        while(p1>=0&&p2>=0)
        {
           if(nums1[p1]<=nums2[p2])
            {
                nums1[k--] = nums2[p2--]; 
            }
            else
            {
               nums1[k--] = nums1[p1--];
            }
        }      
        // System.out.println(p1+" "+k+" "+p2+" "+n);
        while(p2>=0)
        {
            nums1[k--] = nums2[p2--];
        }
    }
}