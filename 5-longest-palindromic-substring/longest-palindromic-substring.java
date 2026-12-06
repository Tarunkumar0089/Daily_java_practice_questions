class Solution {
    public String longest = "";
    public String longestPalindrome(String s) {
        sol(s, 0);
        return longest;
    }
    public void sol(String s, int start) {
        if (start == s.length()) return;  
        int end = start;
        while (end < s.length()) { 
            String sub = s.substring(start, end + 1);
            if (isPalindrome(sub) && sub.length() > longest.length()) {
                longest = sub;
            }
            end++; 
        }

        sol(s, start + 1);  
    }

    public boolean isPalindrome(String str) {
        int left = 0, right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
