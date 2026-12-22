class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        Set<Integer> check = new HashSet<>();
        for(int i =1; i<=n; i++)
            set.add(i);

        for(int i =0; i<n; i++)
           check.add(nums[i]);

           for(int i=1; i<=n; i++){
            if(!check.contains(i))
            list.add(i);
           }

        
        return list;

    }
}