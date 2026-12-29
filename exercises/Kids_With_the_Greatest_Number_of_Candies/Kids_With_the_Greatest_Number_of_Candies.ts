// TypeScript implementation for: Kids With the Greatest Number of Candies
import assert from "node:assert";

function kidsWithCandies(candies: number[], extraCandies: number): boolean[] {
    let maxCandies = 0;
    for (let i = 0; i < candies.length; i++) {
        if (candies[i] > maxCandies) {
            maxCandies = candies[i];
        }
    }

    const haveTheGreatestNumberOfCandies: boolean[] = [];
    for (let i = 0; i < candies.length; i++) {
        haveTheGreatestNumberOfCandies.push((candies[i] + extraCandies) >= maxCandies);
    }

    return haveTheGreatestNumberOfCandies;
};



const candies1 = [2,3,5,1,3], extraCandies1 = 3

assert.deepEqual(kidsWithCandies(candies1, extraCandies1), [true,true,true,false,true])

const candies2 = [4,2,1,1,2], extraCandies2 = 1
assert.deepEqual(kidsWithCandies(candies2, extraCandies2), [true,false,false,false,false])
console.log("Test done.")