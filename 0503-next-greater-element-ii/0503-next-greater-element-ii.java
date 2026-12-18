class Solution {
    public int[] nextGreaterElements(int[] nums) {
         int n = nums.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i= 2*n-1; i>=0; i--){
            int index = i % n; //note
        while(!st.isEmpty() && st.peek()<= nums[index]){
            st.pop();
        }
        if(i<n){//note
        if(!st.isEmpty())
        ans[index]= st.peek();
        else
        ans[index] = -1;
        }

        st.push(nums[index]);
        }
         return ans;
    }
}