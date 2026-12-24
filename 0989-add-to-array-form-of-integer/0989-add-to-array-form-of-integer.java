class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
      
        List<Integer> ans = new ArrayList<>();

        int i = num.length - 1;

        while (i >= 0 || k > 0) {

            if (i >= 0) {
                k += num[i];
                i--;
            }

            ans.add(k % 10);
            k /= 10;
        }

        Collections.reverse(ans);

        return ans;
        
    }
}

/*THE LOGIC IS CORRECT BUT THE NUMBER SIZES CAN BE TOO LARGE
long sum =0;
        for(int n:num){
            sum = sum *10 + n;
        }
        long totalsum = sum+k;
        Stack<Long> st = new Stack<>();
        while(totalsum>0){
            long rem = totalsum % 10;
            st.push(rem);
            totalsum = totalsum/10;
        }
        List<Integer> list = new ArrayList<>();
        while(!st.isEmpty()){
            int n = st.pop().intValue();
            list.add(n);
        }
        return list;
*/