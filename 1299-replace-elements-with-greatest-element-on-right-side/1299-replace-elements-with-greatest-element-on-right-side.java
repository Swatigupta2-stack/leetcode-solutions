class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int greatest = arr[n-1];
        int max = arr[n-1];
        for(int i = n-2; i>=0; i--){
           max = Math.max(arr[i],max);
           arr[i] = greatest;
           greatest = max;
        }
        arr[n-1]= -1;
        return arr;
        
    }
}