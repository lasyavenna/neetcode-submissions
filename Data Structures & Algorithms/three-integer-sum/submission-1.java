class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> output = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length ; i++) {
            int remaining = -(nums[i]);
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                if (nums[left] + nums[right] > remaining) {
                    right--;
                } else if (nums[left] + nums[right] < remaining) {
                    left++;
                } else {
                    List<Integer> triplet = Arrays.asList(nums[i], nums[left], nums[right]);
                    if (!output.contains(triplet)) {
                        output.add(triplet);
                    }
                    left++;
                    right--;
                }
            }
        }
        return output;
    }
}
