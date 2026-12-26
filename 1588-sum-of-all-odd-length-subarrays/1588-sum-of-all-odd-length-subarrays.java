class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
       int k =1;
       int ans =0;
       while(k<= arr.length){
        int left =0;
        int sum =0;
        for(int right =0; right<arr.length; right++){
           sum += arr[right];
           if(right-left+1 ==k){
            ans += sum;
            sum = sum - arr[left];
            left++;
           }
        }
        k = k+2;
       }
       return ans;

    }
}