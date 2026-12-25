class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        Set<Character> set = new HashSet<>();
        for(char c: allowed.toCharArray()){
            set.add(c);
        }
       int count =0;
        for(int i=0; i< words.length; i++){
            String t = words[i];
            Boolean check = true;
            for(char c :t.toCharArray() ){
                if(!set.contains(c))
                check = false;
            }
            if(check) count++;
        }
        return count;
    }
}