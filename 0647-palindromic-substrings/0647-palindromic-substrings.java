class Solution {
    public int countSubstrings(String s) {
       int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {

            // Odd length palindrome
            count += expand(s, i, i);

            // Even length palindrome
            count += expand(s, i, i + 1);
        }

        return count;
    }

    public int expand(String s, int left, int right) {
        int count = 0;

        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {

            count++;

            left--;
            right++;
        }

        return count;
    }
}


/*
Brute force--
int n = s.length();
       int len = n*(n+1)/2; 
       String[] ans = new String[len - n];
       int count =0;
       int k =0;
        for(int i = 0; i<s.length(); i++){
            StringBuilder sb = new StringBuilder();
            sb.append(s.charAt(i));

            for(int j = i+1; j<s.length(); j++){
              sb.append(s.charAt(j));
              ans[k] = sb.toString();
              k++;
              
            }
        }
        for(int i =0; i<k; i++){
            String t = ans[i];
            int left = 0;
            int right = t.length()-1;
            Boolean valid = true;
            while(left<right){
               if(t.charAt(left) != t.charAt(right)){
                valid = false;
                
               }
               left++;
               right--;
               
            }
            if(valid){
                count++;
            }
        }
        return count+n;
*/