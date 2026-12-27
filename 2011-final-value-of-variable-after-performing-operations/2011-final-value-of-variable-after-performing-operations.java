class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int n =0;
        for(String s: operations){
            if(s.equals("++X")|| s.equals("X++")) n++;
            else if(s.equals("--X")|| s.equals("X--")) n--;
        }
        return n;
    }
}