class Solution {
    public int thirdMax(int[] nums) {
        PriorityQueue<Integer> minheap = new PriorityQueue<>();
        Set<Integer> set = new HashSet<>();
        int max = nums[0];
        for(int n: nums){
            set.add(n);
         max = Math.max(max,n);
        }
        if(set.size()<3) return max;


        for(int x: set){
            minheap.add(x);
            if(minheap.size()>3)
            minheap.poll();

        }
        return minheap.peek();
    }
}