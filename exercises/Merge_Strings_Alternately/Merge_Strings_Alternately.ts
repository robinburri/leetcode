import assert from "node:assert";

// TypeScript implementation for: Merge Strings Alternately
function mergeAlternately(word1: string, word2: string): string {
    const longestWordLength = Math.max(word1.length, word2.length);
    let merged = "";
    for (let i = 0; i < longestWordLength; i++) {
        if (i < word1.length) {
            merged += word1.charAt(i);
        }
        if (i < word2.length) {
            merged += word2.charAt(i);
        }
    }
    return merged;
};




// tests
const word1 = "abc";
const word2 = "pqr";
// expected Output: "apbqcr"
assert.strictEqual(mergeAlternately(word1, word2), "apbqcr");
const word3 = "ab";
const word4 = "pqrs";
// expected Output: "apbqrs"
assert.strictEqual(mergeAlternately(word3, word4), "apbqrs");
const word5 = "abcd";
const word6 = "pq";
// expected Output: "apbqcd"
assert.strictEqual(mergeAlternately(word5, word6), "apbqcd");
console.log("all tests passed");