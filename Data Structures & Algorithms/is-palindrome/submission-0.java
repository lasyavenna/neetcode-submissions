class Solution {
    public boolean isPalindrome(String s) {
        // is it case sensitive?
        // can s be an empty string?
        // for loop through 's' and remove any spaces/unvalid chars
        // for loop to check if charAt(i) == charAT(s.length() - 1)
        if (s.length() <= 1) {
            return true;
        } 
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
