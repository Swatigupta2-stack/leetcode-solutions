class Solution {
    public int maxProduct(int[] nums) {
        
        
        int maxproduct = nums[0];
        int minproduct = nums[0];
        int ans = nums[0];
        for(int i=1; i<nums.length; i++){
            int n =nums[i];
            if(n<0){
                int temp =maxproduct;
                maxproduct = minproduct;
                minproduct = temp;
            }
           
            maxproduct = Math.max(n, maxproduct*n);
            minproduct = Math.min(n, minproduct*n);
            ans = Math.max(ans, maxproduct);
        }
        return ans;
    }
}