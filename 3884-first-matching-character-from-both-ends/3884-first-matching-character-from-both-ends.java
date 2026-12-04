class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        
        // Loop from the start up to the middle of the string
        for (int i = 0; i <= (n - 1) / 2; i++) {
            // Compare character from the front with its mirror character from the end
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        
        // Return -1 if no matching characters are found
        return -1;
    }

    // Optional: Main method for local testing
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.firstMatchingIndex("abcacbd")); // Output: 1
        System.out.println(sol.firstMatchingIndex("abc"));     // Output: 1
        System.out.println(sol.firstMatchingIndex("abcdab"));  // Output: -1
    }
}
