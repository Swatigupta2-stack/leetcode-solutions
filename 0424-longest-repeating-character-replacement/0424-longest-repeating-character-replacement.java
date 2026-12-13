class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;

        for (int right = 0; right < n; right++) {
            
            freq[s.charAt(right) - 'A']++; //mind the RIGHT & ++
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);

            if ((right - left + 1) - maxFreq > k) {//memorize
                
                freq[s.charAt(left) - 'A']--;//mind the LEFT & --
                left++;
            }
        }

        return n - left;
    }
}