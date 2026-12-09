class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans= new int[n];
        int[] prefix = new int[n];
        int[] sufix =new int[n];
        prefix[0]=1;
        sufix[n-1]=1;
        int ppr =1;
        int spr =1;
        for(int i =1; i<n; i++){
            ppr = ppr*nums[i-1];
            prefix[i] = ppr;
        }
        for(int i =n-2; i>=0; i--){
            spr = spr*nums[i+1];
            sufix[i] = spr;
        }

        for(int i =0; i<n; i++){
            ans[i] = prefix[i]*sufix[i];
        }
        return ans;
    }
}