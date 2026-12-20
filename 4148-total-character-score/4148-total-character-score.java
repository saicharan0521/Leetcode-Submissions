class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] arr = new int[26];
        int sum=0;
        for(int i=0;i<word.length();i++)
        {
            arr[word.charAt(i)-'a']++;
        }
        for(int i=0;i<limits.length;i++)
        {
            sum+=arr[chars.charAt(i)-'a']>=limits[i]?limits[i]:arr[chars.charAt(i)-'a'];
        }
        return sum;
    }
}