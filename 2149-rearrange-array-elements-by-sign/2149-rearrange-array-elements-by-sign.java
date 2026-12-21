class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] parr = new int[n/2];
        int[] narr = new int[n/2];
        int ni =0, pi=0;
        for(int i =0; i<n ; i++){
            if(nums[i]<0){
                narr[ni] = nums[i];
                ni++;
            }
            else{
                parr[pi] = nums[i];
                pi++;
            }
        }

        int[] ans = new int[n];
        int i=0,j=0;
        while(i<n){
            ans[i] = parr[j];
            i++;
            ans[i] = narr[j];
            i++;
            j++;
        }
        return ans;
    }
}