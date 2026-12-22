class Solution {
    public int[] findPeakGrid(int[][] mat) 
    {
        int low = 0;
        int high = mat[0].length-1;

        while(low<=high)
        {
            int mid = (low+high)/2;
            int indx = 0;
            for(int i=1;i<mat.length;i++)
            {
                if(mat[i][mid]>mat[indx][mid])
                    indx = i;
            }

            int val = mat[indx][mid];
            System.out.println(val);
            int left = mid-1>=0?mat[indx][mid-1]:-1;
            int right = mid+1<mat[0].length?mat[indx][mid+1]:-1;

            if(val<left)
            {
                high = mid-1;
            }
            else if(val<right)
                low = mid+1;
            else
                return new int[]{indx,mid};
        }

        return new int[]{0,0};
    }
}