class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        List<Integer> list = new ArrayList<>();

        int n = nums.length; 
       
        int i =0;
        while(i<n){
            list.add(index[i], nums[i]);
            i++;
        }
        int[] target = new int[list.size()];
        for(int j =0; j< list.size(); j++){
            target[j] = list.get(j);
        }
        return target;


    }
}