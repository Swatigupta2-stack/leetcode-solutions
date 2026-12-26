class Solution {
    public int addDigits(int num) {
        if(num ==0) return 0;
        int n = num;
          int sum =0;
        while(n !=0){
            int rem = n% 10;
            sum = sum + rem;
            n = n/10;
            if(n==0 && sum>9){
                n = sum;
                sum =0;
            }
        }
        return sum;
    }
}