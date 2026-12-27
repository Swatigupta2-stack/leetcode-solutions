class Solution {
    public int maxProduct(int[] nums) {
        int max1 =0;
        int max2=0;


        for(int i =0; i<nums.length; i++){
          if(nums[i]>max1){
            int temp = max1;
            max1 = nums[i];
            max2 = temp;
          }
          else max2 = Math.max(max2, nums[i]);
        }
        return (max1-1)*(max2-1);
    }
}