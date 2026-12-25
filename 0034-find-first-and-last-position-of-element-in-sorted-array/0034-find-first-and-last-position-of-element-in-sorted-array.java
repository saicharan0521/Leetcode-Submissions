class Solution {
    public int[] searchRange(int[] arr, int target) 
    {
        int low = 0;
        int high = arr.length-1;
        int lower_bound = -1;
        int upper_bound = -1;

        while(low<=high)
        {
            int mid = (low+high)/2;
            if(arr[mid]==target)
            {
                lower_bound = mid;
            }
            if(arr[mid]>=target)
                high = mid-1;
            else
                low = mid+1;
        }
        low = 0;high = arr.length-1;
        while(low<=high)
        {
            int mid = (low+high)/2;
            if(arr[mid]==target)
            {
                upper_bound = mid;
            }
            if(arr[mid]<=target)
                low = mid+1;
            else
                high = mid-1;
        }
        int[] res = {lower_bound,upper_bound};
        return res;
    }
}