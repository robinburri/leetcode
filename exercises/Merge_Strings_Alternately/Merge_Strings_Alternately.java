// Java implementation for: Merge Strings Alternately
class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int len = Math.max(word1.length(), word2.length());

        for (int t = 0; t < len; t++) {
            if (t < word1.length()) {
                sb.append(word1.charAt(t));
            }
            if (t < word2.length()) {
                sb.append(word2.charAt(t));
            }
        }

        return sb.toString();
    }
}

// tests
class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String[][] cases = {
            // {word1, word2, expected}
            {"abc", "pqr", "apbqcr"},
            {"ab", "pqrs", "apbqrs"},
            {"abcd", "pq", "apbqcd"},
        };

        for (String[] c : cases) {
            String actual = solution.mergeAlternately(c[0], c[1]);
            if (!actual.equals(c[2])) {
                throw new AssertionError(
                    "mergeAlternately(\"" + c[0] + "\", \"" + c[1] + "\") expected \""
                    + c[2] + "\" but got \"" + actual + "\"");
            }
        }
        System.out.println("all tests passed");
    }
}
