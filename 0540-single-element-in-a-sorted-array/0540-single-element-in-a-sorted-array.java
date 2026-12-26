class Solution {
    public int singleNonDuplicate(int[] arr) 
    {
        int low = 0;
        int high = arr.length-1;
        while(low<=high)
        {
            int mid = (low+high)/2;

            if(mid+1==arr.length||mid-1<0)
                return arr[mid];
            if(arr[mid-1]!=arr[mid]&&arr[mid]!=arr[mid+1])
                return arr[mid];
            if(arr[mid]==arr[mid-1])
            {
                if(mid%2==0&&(mid-1)%2!=0)
                    high = mid-1;
                else
                    low = mid+1;
            }
            else
            {
                if(mid%2==0&&(mid+1)%2!=0)
                    low = mid+1;
                else
                    high = mid-1;
            }
        }
        return -1;
    }
}