class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n: nums){
            map.put(n, map.getOrDefault(n,0)+1);
        }

        Integer[] arr = new Integer[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i];
        }

        Arrays.sort(arr, (a, b) -> {

            if (!map.get(a).equals(map.get(b))) {
                return map.get(a) - map.get(b);//+ve result, b comes firts, -ve, a first
            }
            //if both have same frequency..we need to arrange them in desc. order
            return b - a;//+ve, b first then a,,,-ve a first
        });

        for (int i = 0; i < nums.length; i++) {
            nums[i] = arr[i];
        }

        return nums;
    }
}