class Solution {
    public int pivotIndex(int[] nums) {
        int leftsum=nums[0];
        int rightsum =0;
        for(int i =1; i<nums.length; i++){
           rightsum += nums[i];
        }
        if(rightsum==0) return 0;

        for(int i=1; i<nums.length; i++){
          rightsum = rightsum- nums[i];
          if(leftsum == rightsum) return i;
          else{
            leftsum = leftsum + nums[i];
          }
        }
        return -1;
    }
}