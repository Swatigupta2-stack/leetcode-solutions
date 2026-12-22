class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] arr = new int[m+n];
        int k=0, i=0,j=0;

        while(k<m+n){
            if(i<m && j<n){
                if(nums1[i]<=nums2[j]){
                    arr[k] = nums1[i];
                    i++;
                }else{
                    arr[k] = nums2[j];
                    j++;
                }
            }
            else if(i==m && j<n){
                arr[k] = nums2[j];
                j++;
            }
            else if(j==n && i<m){
                arr[k] = nums1[i];
                i++;
            }
            k++;
        }

        for(int l =0; l<m+n; l++){
            nums1[l] = arr[l];
        }
    }
}