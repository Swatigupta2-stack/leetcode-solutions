class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);//sort kyunki agar adjecent equal hua to second wale index ele ka addition SKIP kar sake
        List<List<Integer>> ans = new ArrayList<>();
        subfunc(nums, ans, 0, new ArrayList<>());
        return ans;
    }
    public void subfunc(int[] nums, List<List<Integer>> ans, int index, List<Integer>sublist){
       //adding the ele of sublist before removing
       if(!ans.contains(sublist)) //CANNOT use this since TLE and all test cases did not pass
        ans.add(new ArrayList<>(sublist));
       

        for(int i = index; i<nums.length; i++){
           // if(i > index && nums[i] == nums[i-1]) {
           //     continue;
           // }
            sublist.add(nums[i]);
            //recursive call fro complete array
            subfunc(nums, ans, i+1,sublist);
            //backtracking to check the NOTPICK , means removing last data
            sublist.remove(sublist.size()-1);

        }
    }
}