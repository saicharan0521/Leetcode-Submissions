class Solution {

    void PSE(int[] arr,int[] pse)
    {
        Stack<Integer> st = new Stack<Integer>();
        for(int i=0;i<arr.length;i++)
        {
            while(!st.isEmpty()&&arr[st.peek()]>arr[i])
            {
                st.pop();
            }
            pse[i] = st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        
    }
    void NSE(int[] arr,int[] nse)
    {
        Stack<Integer> st = new Stack<Integer>();
        for(int i=arr.length-1;i>=0;i--)
        {
            while(!st.isEmpty()&&arr[st.peek()]>=arr[i])
            {
                st.pop();
            }
            nse[i] = st.isEmpty()?arr.length:st.peek();
            st.push(i);
        }
        
    }
    void PGE(int[] arr,int[] pge)
    {
        Stack<Integer> st = new Stack<Integer>();
        for(int i=0;i<arr.length;i++)
        {
            while(!st.isEmpty()&&arr[st.peek()]<arr[i])
            {
                st.pop();
            }
            pge[i] = st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        
    }
    void NGE(int[] arr,int[] nge)
    {
        Stack<Integer> st = new Stack<Integer>();
        for(int i=arr.length-1;i>=0;i--)
        {
            while(!st.isEmpty()&&arr[st.peek()]<=arr[i])
            {
                st.pop();
            }
            nge[i] = st.isEmpty()?arr.length:st.peek();
            st.push(i);
        }
        
    }

    public long subArrayRanges(int[] nums) 
    {
        int[] pse = new int[nums.length];
        int[] nse = new int[nums.length];
        int[] pge = new int[nums.length];
        int[] nge = new int[nums.length];
        PGE(nums,pge);
        PSE(nums,pse);
        NSE(nums,nse);
        NGE(nums,nge);
        long max = 0;
        long min = 0;
        for(int i=0;i<nums.length;i++)
        {
            max+=1L*nums[i]*(nge[i]-i)*(i-pge[i]);
            min+=1L*nums[i]*(nse[i]-i)*(i-pse[i]);
        }
        return max-min;
    }
}