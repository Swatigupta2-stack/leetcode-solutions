class Solution {
    public List<Integer> getRow(int rowIndex) {
         List<Integer> list = new ArrayList<>();
        List<List<Integer>>ans = new ArrayList<>();
        list.add(1);
        ans.add(new ArrayList<>(list));
      
        System.out.println(ans);
            for(int k=1; k<=rowIndex; k++){
                list = new ArrayList();
                list.add(1);
                List<Integer> li = ans.get(k-1);
                for(int j=1; j<li.size(); j++){
                    list.add(li.get(j-1) + li.get(j));
                }
                list.add(1);
                ans.add(list);
            }
        
        return ans.get(rowIndex);
    }
}