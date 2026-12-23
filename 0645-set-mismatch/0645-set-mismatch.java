class Solution {
    public int[] findErrorNums(int[] nums) {
        int k = nums.length;
        int[] ans = new int[2];
        Set<Integer> set = new HashSet<>();

        for(int n: nums){
            if(!set.add(n))
            ans[0] = n;
        set.add(n);
        }

        for(int i=1; i<=k; i++){
            
            if(!set.contains(i))
            ans[1] = i; 

        }
        return ans;
        
    }
}