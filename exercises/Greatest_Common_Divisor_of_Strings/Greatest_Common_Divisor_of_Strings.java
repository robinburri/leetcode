// Java implementation for: Greatest Common Divisor of Strings
class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if (!str2.concat(str1).equals(str1.concat(str2)))
            return "";
        int md = findGcdModulo(str1.length(), str2.length());
        return str1.substring(0, md);
    }

    private static int findGcdModulo(int big, int small) {
        while (small != 0) {
            int remainder = big % small;
            big = small;
            small = remainder;
        }
        return big;
    }
}

class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        String word1 = "ABCABC";
        String word2 = "ABC";
        String result = solution.gcdOfStrings(word1, word2);
        if (!result.equals("ABC")) {throw new AssertionError("Should be : ABC");}


        String word3 = "ABABAB";
        String word4 = "ABAB";
        String result2 = solution.gcdOfStrings(word3, word4);
        if (!result2.equals("AB")) {throw new AssertionError("Should be : AB");}


        String word5 = "LEET";
        String word6 = "CODE";
        String result3 = solution.gcdOfStrings(word5, word6);
        if (!result3.equals("")) {throw new AssertionError("Should be : ''");}


        String word7 = "AAAAAB";
        String word8 = "AAA";
        String result4 = solution.gcdOfStrings(word7, word8);
        if (!result4.equals("")) {throw new AssertionError("Should be : ''");}

        System.out.println("all tests passed");
    }
}
