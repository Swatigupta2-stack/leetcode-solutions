class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] counts = new int[26];
        int left = 0;
        int maxFreq = 0;

        for (int right = 0; right < n; right++) {
            int idx = s.charAt(right) - 'A';
            counts[idx]++;
            maxFreq = Math.max(maxFreq, counts[idx]);

            if ((right - left + 1) - maxFreq > k) {
                int leftIdx = s.charAt(left) - 'A';
                counts[leftIdx]--;
                left++;
            }
        }

        return n - left;
    }
}