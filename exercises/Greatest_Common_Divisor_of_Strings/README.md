# Greatest Common Divisor of Strings

# Takeaways
What to remember
1. The concatenation test

a + b === b + a is true exactly when a and b are both repetitions of the same block.

"ABAB" + "AB" gives the same string in either order, so they share a block.
"LEET" + "CODE" doesn't, so there's no common divisor.
2. Euclid's algorithm

gcd(a, b) = gcd(b, a % b), until b is 0. Learn this one by heart. It runs in O(log(min(a, b))) and appears in problems about fractions, cycles, rotations and tiling.

3. The general idea: turn a string problem into a number problem

A divisor string's length must divide both string lengths, so the longest possible length is gcd(n, m). Once you know a common block exists, you don't have to search through candidates: you can compute the answer's length directly.

The habit to build is to ask: "What must be true of any valid answer?" Here that question reduces up to 1000 candidate prefixes to one.

## Description

For two strings s and t, we say "t divides s" if and only if s = t + t + t + ... + t + t (i.e., t is concatenated with itself one or more times).

Given two strings str1 and str2, return the largest string x such that x divides both str1 and str2.

 

## Examples

Example 1:

Input: str1 = "ABCABC", str2 = "ABC"

Output: "ABC"

Example 2:

Input: str1 = "ABABAB", str2 = "ABAB"

Output: "AB"

Example 3:

Input: str1 = "LEET", str2 = "CODE"

Output: ""

Example 4:

Input: str1 = "AAAAAB", str2 = "AAA"

Output: ""

## Constraints

1 <= str1.length, str2.length <= 1000
str1 and str2 consist of English uppercase letters.


