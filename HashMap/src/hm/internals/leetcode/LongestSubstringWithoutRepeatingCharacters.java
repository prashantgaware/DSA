package hm.internals.leetcode;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int length = longestSubstring(s);
        System.out.println("The length of the longest substring without repeating characters is: " + length);
    }

    /**
     * Returns the max length of substring without repeating characters
     * @param s string
     * @return max length of substring without repeating characters
     * Approach: Sliding window with HashMap
     * 1. Create a HashMap to store the characters and their indices.
     * 2. Use two pointers, i and j, to represent the current window of characters.
     * 3. Iterate through the string with pointer i.
     * 4. If the character at index i is already in the HashMap,
     *    update the pointer j to the maximum of its current value and the index of the character in the HashMap.
     * 5. Update the HashMap with the current character and its index.
     * 6. Calculate the length of the current window (i - j + 1) and
     *    update the max length if it's greater than the previous max.
     * 7. Return the max length after iterating through the string.
     * Time Complexity: O(n), where n is the length of the string.
     *    Each character is processed at most twice (once by i and once by j).
     * Space Complexity: O(min(n, m)),
     *    where n is the length of the string and m is the size of the character set (e.g., 26 for lowercase English letters). In the worst case, we may need to store all characters in the HashMap.
     */
    public static int longestSubstring(String s){
        if (s == null || s.length() == 0){
            return 0;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        int max = 0;
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (map.containsKey(c)){
                j = Math.max(j, map.get(c) + 1);
            }
            map.put(c, i);
            max = Math.max(max, j - i + 1);
        }
        return max;
    }
}
