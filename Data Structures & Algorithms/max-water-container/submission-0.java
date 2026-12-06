class Solution {
    public int maxArea(int[] heights) {
        // is it asking me to find the largest two numbers in the array?
        // are the heights sorted?
        // Can the array have 0 elements? (empty array)
        // Ohhh so the container is the width (right index - left index) x min(heights at left and right index)
        // could have left and right pointer, compare the areas and keep track of max to compare with. max will then become the new max
        int left = 0;
        int right = heights.length - 1;
        int max = 0;
        while (left < right) {
            int area = (right - left) * (Math.min(heights[left], heights[right]));
            if (area > max) {
                max = area;
            }
            if (heights[left] > heights[right]) {
                right--;
            } else {
                left++;
            }
        }

        return max;
    }
}
