class Solution {
    public int trap(int[] height) {
        //NOTE
        int[] leftMax = new int[height.length];
        leftMax[0] = height[0];

        for(int i =1; i<height.length; i++){// 0 se lekar i tak
            leftMax[i] = Math.max(leftMax[i-1], height[i]);
        }
        int[] rightMax = new int[height.length];
        rightMax[height.length-1] = height[height.length-1];

         for(int i =height.length-2; i>=0; i--){//n-1 se lekar i tak
            rightMax[i] = Math.max(rightMax[i+1], height[i]);
        }
        int water=0, total =0;

        for(int i =0; i<height.length; i++){
            water = Math.min(leftMax[i], rightMax[i]) - height[i];
            total += water;
        }

        return total;
        
    }
}

/*
For every index, calculate:
- leftMax[i] = tallest bar from index 0 to i.
- rightMax[i] = tallest bar from index i to the last index.
*/