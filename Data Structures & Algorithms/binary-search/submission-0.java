class Solution {
    public int search(int[] nums, int target) {
        // min size of nums array? can it be empty?
        // output: if it exists, return index
        // else return -1.
        // O(log n)
        // brute force - for loop (which takes O(n))
        // binary search, divide the problem in half and recurse?
        if (nums.length < 1) {
            return -1;
        }
        int start = 0;
        int end = nums.length - 1;

        return bst(start, end, nums, target);
    }
    public int bst(int start, int end, int[] nums, int target) {
        if (start == end && nums[start] != target) {
            return -1;
        }

        int mid = (end + start)/2;
        if (nums[mid] == target) {
            return mid;
        } else if (nums[mid] > target) {
            return bst(start, mid, nums, target);
        } else {
            return bst(mid + 1, end, nums, target);
        }
    }
}
