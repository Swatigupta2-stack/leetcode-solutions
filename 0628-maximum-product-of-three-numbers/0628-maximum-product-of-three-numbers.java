class Solution {
    public int maximumProduct(int[] nums) {
      Arrays.sort(nums);
      int n = nums.length;
      int t = n-3;
      int pr =1;
      for(int i =t ; i<nums.length; i++){
        pr = pr*nums[i];
      } 
       int pr2 = nums[0] * nums[1] * nums[n-1];
      return Math.max(pr, pr2);
    }
}