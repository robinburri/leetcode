// Java implementation for: Kids With the Greatest Number of Candies

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandy = 0;
        for (int candy : candies) {
            if (candy > maxCandy) {
                maxCandy = candy;
            }
        }
        ArrayList<Boolean> result = new ArrayList<Boolean>();
        for (int i = 0; i < candies.length; i++) {
                result.add((candies[i] + extraCandies) >= maxCandy);
        }
        return result;
    }
}
