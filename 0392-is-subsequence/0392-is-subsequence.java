class Solution {
    public boolean isSubsequence(String s, String t) {
        int pos=0;
        if(s.length()==0) return true;
        for(int i =0; i<t.length(); i++){
            if(t.charAt(i) == s.charAt(pos)){
                if(pos<s.length())
                if(pos==s.length()-1) return true;
                else pos++;
                //if(i== t.length()-1 && pos !=s.length()-1) return false;
                
            }
        }
        return false;
    }
}