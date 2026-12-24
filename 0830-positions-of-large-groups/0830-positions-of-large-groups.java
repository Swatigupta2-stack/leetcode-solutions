class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {

        List<List<Integer>> ans =new ArrayList<>();

        int i= 0;
        int n =s.length();

        while (i<n) {
            int j =i;
            while (j <n && s.charAt(i)== s.charAt(j)) {
                j++;
            }

         if (j-i>= 3) {
                List<Integer> list = new ArrayList<>();
                list.add(i);
         list.add(j - 1);
                ans.add(list);
            }
            i =j;
        }

        return ans;
    }
}  
    