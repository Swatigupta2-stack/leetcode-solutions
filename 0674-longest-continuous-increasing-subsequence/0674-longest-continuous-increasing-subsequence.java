class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int count =0;
        int max =1;
        for(int i =0; i<nums.length-1; i++){
            count++;
             max = Math.max(max, count);
            if(nums[i+1] <= nums[i])
            {
                count =0;
            }
            if(i+1 == nums.length-1 && nums[i+1]>nums[i]) {
                count++;
                max = Math.max(max, count);
            }
        }
        return max;
    }
}