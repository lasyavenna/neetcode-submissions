class Solution {
    public boolean isHappy(int n) {
        // what is a non cyclical number?
        // +ve num = sum of squares of its digits
        // so 10 = 1^2 + 0^2 and 9 = 9^2?
        // repeat until number equals 1 or loops
        // if it stops at 1, the number is non-cyclical
        // how do we know if it's in a infinite loop?
        Set<Integer> nums = new HashSet<>();
        while (n != 1) {
            nums.add(n);
            n = sum(n);
            if (nums.contains(n)) {
                return false;
            }
        }
        return true;
    }
    public int sum(int n) {
        int sum = 0;
        while (n != 0) {
            int digit = n % 10;
            sum += digit * digit;
            n = n / 10;
        }

        return sum;
    }
}
