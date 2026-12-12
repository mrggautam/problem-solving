class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet();

        for(int num: nums) {
            set.add(num);
        }

        int result=0;
        for(int i=0; i<nums.length; i++) {
            if(isSequenceStart(set, nums[i])) {
                int count=0;
                while(set.contains(nums[i]+count)) {
                    count++;
                }
                result = Math.max(result, count);
            }
        }
        return result;
    }

    private boolean isSequenceStart(Set<Integer> set, int n) {
        return !set.contains(n-1);
    }
}
