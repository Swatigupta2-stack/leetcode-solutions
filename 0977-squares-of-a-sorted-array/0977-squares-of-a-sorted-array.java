class Solution {
    public int[] sortedSquares(int[] nums) {
        List<Integer> odd = new ArrayList<>();
        List<Integer> even =  new ArrayList<>();

        for(int i =0; i<nums.length; i++){
            if(nums[i]<0){
                int os = nums[i]*nums[i];
                odd.add(os);
            }
            else if(nums[i]>=0){
                int es = nums[i]*nums[i];
                even.add(es);
            }
        }
          int[] ans = new int[nums.length];
          int i =0, e =0,o=odd.size()-1;
          while(i<nums.length){
            if(o>=0 && e<even.size())
            {
            if(odd.get(o)< even.get(e)){
                ans[i] = odd.get(o);
                o--;
            }
            else{
                ans[i] = even.get(e);
                e++;
            }
           }
           else{
           if(o>=0){
             ans[i] = odd.get(o);
                o--;
           }
           if(e<even.size()){
             ans[i] = even.get(e);
                e++;
           }
          }
          i++;
          }
          return ans;
    
    }
}