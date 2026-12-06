class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // ascending order?
        // return: the two indices that add upto target
        // is there always a valid solution?
        // can numbers be an empty array?
        // can target be a negative number?
        // brute force, have 2 for loops
        // two pointer?
        int[] output = new int[2];
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            if (numbers[left] + numbers[right] > target) {
                right--;
            } else if (numbers[left] + numbers[right] < target) {
                left++;
            } else {
                output[0] = left + 1;
                output[1] = right + 1;
                break;
            }
        }

        return output;
    }
}
