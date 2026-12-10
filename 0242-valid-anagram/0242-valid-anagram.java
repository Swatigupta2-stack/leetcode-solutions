class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length()) return false;
        int[] freq =new int[26];
        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i) - 'a']++;  //freq[a-a] by ascii value =freq[0]...freq[0]++ means freq[0]=1;
            freq[t.charAt(i) - 'a']--; // freq[n-a]-- = freq[14]-- = -1;

        }
        for(int x: freq){
            if(x!=0)
            return false;
        }
       return true;
       

        
    }
}