class Solution {
    void reverse(int indx,int[] arr)
    {
        int n = (indx+arr.length-1)/2;
        int j = 0;
        for(int i=indx;i<=n;i++)
        {
            int temp = arr[i];
            arr[i] = arr[arr.length-j-1];
            arr[arr.length-j-1]=temp;
            j++;
        }
    }
    public void nextPermutation(int[] arr) 
    {
        int indx = -1;
        int next = -1;
        for(int i=arr.length-1;i>0;i--)
        {
            if(arr[i]>arr[i-1])
            {
                indx = i-1;
                break;
            }
            
        }

        if(indx!=-1)
        {
            for(int i=indx+1;i<arr.length;i++)
            {
                if(arr[i]>arr[indx]&&(next==-1||arr[next]>=arr[i]))
                {
                    next = i;
                }
            }
            if(next!=-1)
            {
                int temp = arr[indx];
                arr[indx] = arr[next];
                arr[next]=temp;
            }
        }
        reverse(indx+1,arr);
    }
}