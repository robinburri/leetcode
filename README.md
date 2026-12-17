# LeetCode 75 Exercises

This repository contains implementations of the LeetCode 75 exercises in both TypeScript and Java.

## Directory Structure

Each exercise has its own directory under `exercises/` containing:
- `.ts` file for TypeScript implementation
- `.java` file for Java implementation  
- `README.md` file for exercise description, examples, and constraints

## Running the Exercises

### TypeScript

To run TypeScript files with `--watch` mode:

```bash
# Navigate to the specific exercise directory
cd exercises/Exercise_Name

# Install TypeScript globally (if not already installed)
npm install -g typescript

# Run with ts-node in watch mode
npx ts-node --watch Exercise_Name.ts
```

Alternatively, you can compile and run:

```bash
# Compile TypeScript to JavaScript
tsc Exercise_Name.ts

# Run the compiled JavaScript
node Exercise_Name.js
```

For watch mode during development:

```bash
# Install ts-node-dev for better watch experience
npm install -g ts-node-dev

# Run with watch mode
ts-node-dev --respawn Exercise_Name.ts
```

### Java

To compile and run Java files:

```bash
# Navigate to the specific exercise directory
cd exercises/Exercise_Name

# Compile the Java file
javac Exercise_Name.java

# Run the compiled class
java Exercise_Name
```

For development with automatic recompilation:

```bash
# Some IDEs provide auto-compilation, or you can use:
# On Linux/Mac:
while true; do javac Exercise_Name.java && java Exercise_Name; sleep 1; done

# On Windows (PowerShell):
while ($true) { javac Exercise_Name.java; java Exercise_Name; Start-Sleep -Seconds 1 }
```

## Quick Setup

### TypeScript Setup

1. Install Node.js and npm
2. Install TypeScript:
   ```bash
   npm install -g typescript
   ```
3. Install ts-node for direct execution:
   ```bash
   npm install -g ts-node
   ```
4. Optional: Install ts-node-dev for better development experience:
   ```bash
   npm install -g ts-node-dev
   ```

### Java Setup

1. Install JDK (Java Development Kit)
2. Verify installation:
   ```bash
   java -version
   javac -version
   ```

## Exercise List

All 75 exercises from LeetCode Explore are included, organized by category:

### Array / String
- Merge Strings Alternately
- Greatest Common Divisor of Strings
- Kids With the Greatest Number of Candies
- Can Place Flowers
- Reverse Vowels of a String
- Reverse Words in a String
- Product of Array Except Self
- Increasing Triplet Subsequence
- String Compression

### Two Pointers
- Move Zeroes
- Is Subsequence
- Container With Most Water
- Max Number of K-Sum Pairs

### Sliding Window
- Maximum Average Subarray I
- Maximum Number of Vowels in a Substring of Given Length
- Max Consecutive Ones III
- Longest Subarray of 1's After Deleting One Element

### Prefix Sum
- Find the Highest Altitude
- Find Pivot Index

### Hash Map / Set
- Find the Difference of Two Arrays
- Unique Number of Occurrences
- Determine if Two Strings Are Close
- Equal Row and Column Pairs

### Stack
- Removing Stars From a String
- Asteroid Collision
- Decode String

### Queue
- Number of Recent Calls
- Dota2 Senate

### Linked List
- Delete the Middle Node of a Linked List
- Odd Even Linked List
- Reverse Linked List
- Maximum Twin Sum of a Linked List

### Binary Tree - DFS
- Maximum Depth of Binary Tree
- Leaf-Similar Trees
- Count Good Nodes in Binary Tree
- Path Sum III
- Longest ZigZag Path in a Binary Tree
- Lowest Common Ancestor of a Binary Tree

### Binary Tree - BFS
- Binary Tree Right Side View
- Maximum Level Sum of a Binary Tree

### Binary Search Tree
- Search in a Binary Search Tree
- Delete Node in a BST

### Graphs - DFS
- Keys and Rooms
- Number of Provinces
- Reorder Routes to Make All Paths Lead to the City Zero
- Evaluate Division

### Graphs - BFS
- Nearest Exit from Entrance in Maze
- Rotting Oranges

### Heap / Priority Queue
- Kth Largest Element in an Array
- Smallest Number in Infinite Set
- Maximum Subsequence Score
- Total Cost to Hire K Workers

### Binary Search
- Guess Number Higher or Lower
- Successful Pairs of Spells and Potions
- Find Peak Element
- Koko Eating Bananas

### Backtracking
- Letter Combinations of a Phone Number
- Combination Sum III

### DP - 1D
- N-th Tribonacci Number
- Min Cost Climbing Stairs
- House Robber
- Domino and Tromino Tiling

### DP - Multidimensional
- Unique Paths
- Longest Common Subsequence
- Best Time to Buy and Sell Stock with Transaction Fee
- Edit Distance

### Bit Manipulation
- Counting Bits
- Single Number
- Minimum Flips to Make a OR b Equal to c

### Trie
- Implement Trie (Prefix Tree)
- Search Suggestions System

### Intervals
- Non-overlapping Intervals
- Minimum Number of Arrows to Burst Balloons

### Monotonic Stack
- Daily Temperatures
- Online Stock Span