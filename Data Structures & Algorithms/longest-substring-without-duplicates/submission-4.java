class Solution {
    public int lengthOfLongestSubstring(String s) {
        // have a set keep track of unique values
        // check if set has the character
        // if it has it
        // record maxlength
        // remove from left until the first repeating character is gone
        Set<Character> substring = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);
            while(substring.contains(current)) {
                substring.remove(s.charAt(left));
                left++;
            }

            substring.add(current);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
