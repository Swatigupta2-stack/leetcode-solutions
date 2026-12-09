class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int s =0;
        int m=0;
        int e =n-1;

        int temp =0;
        int emp=0;
        while(m<=e){
            if(nums[m]==0){
               temp =nums[s];
               nums[s] = nums[m];
               nums[m] = temp;
               s++; 
               m++;
            }
            else if(nums[m]==1){
                m++;
            }
            else{
                emp =nums[m];
               nums[m] = nums[e];
               nums[e] = emp;
               e--;
            }
        }
        
    }
}