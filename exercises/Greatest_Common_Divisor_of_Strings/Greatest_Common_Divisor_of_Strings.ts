import assert from "node:assert";
// TODO: Implement the solution here
function gcdOfStrings(str1: string, str2: string): string {
    if (str1 + str2 !== str2 + str1) return "";
    const commonDivisor = gcd(str1.length, str2.length)
    return str1.substring(0, commonDivisor);
}

function gcd(big: number, small: number): number {
    while(small != 0) {
        const remainder = big % small;
        big = small;
        small = remainder;
    }
    return big;
}





// tests
const word1 = "ABCABC";
const word2 = "ABC";

assert.strictEqual(gcdOfStrings(word1, word2), "ABC");
const word3 = "ABABAB";
const word4 = "ABAB";

assert.strictEqual(gcdOfStrings(word3, word4), "AB");
const word5 = "LEET";
const word6 = "CODE";

assert.strictEqual(gcdOfStrings(word5, word6), "");
const word7 = "AAAAAB";
const word8 = "AAA";

assert.strictEqual(gcdOfStrings(word7, word8), "");
console.log("all tests passed");