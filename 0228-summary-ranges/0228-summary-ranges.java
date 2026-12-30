class Solution {
    public List<String> summaryRanges(int[] nums) {

        List<String> ans = new ArrayList<>();

        if (nums.length == 0) return ans;

        int a = nums[0];

        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i + 1] != nums[i] + 1) {

                int b = nums[i];

                if (a == b) {
                    ans.add(String.valueOf(a));
                } else {
                    ans.add(a + "->" + b);
                }

                a = nums[i + 1];
            }
        }

        // Handle the last range
        int b = nums[nums.length - 1];

        if (a == b) {
            ans.add(String.valueOf(a));
        } else {
            ans.add(a + "->" + b);
        }

        return ans;
    }
}