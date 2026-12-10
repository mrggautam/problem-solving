class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;

        if(n==0)
          return nums;

        int[] result = new int[2*n];


        for(int i=0;i<n;i++) {
            result[i]=nums[i];
            result[i+n]=nums[i];
        }
        return result;
    }
}