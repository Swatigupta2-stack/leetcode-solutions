class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        //subarrays whose maximum is lesser/equal Right - subarrays whose maximum is lesser than Left
        return totalSubarray(nums, right) - totalSubarray(nums, left-1);
    }
    private int totalSubarray(int[] nums, int bound){
        int curr=0;
        int ans=0;
        for(int num:nums){
            if(num<=bound){
                curr++;
            }
            else{
                curr =0;
            }
            ans += curr;
        }
        return ans;
    }
}