class Solution {
    public void sortColors(int[] nums) {
        int x =0;
        int y =0;
        int z =0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==0) x++;
            if(nums[i]==1) y++;
            if(nums[i]==2) z++;
        }
            for(int i=0; i<nums.length; i++){
                if(x>0){
                    nums[i]=0;
                    x--;
                }
                else if(y>0){
                    nums[i] =1;
                    y--;
                }
                else if(z>0){
                    nums[i] =2;
                    z--;
                }
            }
        
    }
}