class Solution {
    public int[] shuffle(int[] nums, int n) {
        int i =0;
        int j =n;
        int[] arr = new int[2*n];
        int k =0;
        while(j< nums.length){
          arr[k] = nums[i];
          i++;
          k++;
          arr[k] = nums[j];
          j++;
          k++;  
        }
        return arr;
    }
}