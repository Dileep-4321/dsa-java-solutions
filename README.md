# DSA Java Solutions

A structured, self-verified collection of **Data Structures and Algorithms** implementations in **Java**, organized across **13 core computer science topics** for Software Engineering placement preparation.

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Topics](https://img.shields.io/badge/Topics-13_Core_Categories-1F2937?style=flat-square)
![Solutions](https://img.shields.io/badge/Verified_Solutions-26-22C55E?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)

---

## Overview

Every file in this repository is a standalone, compilable Java implementation containing:
- **Problem Statement**
- **Algorithm Explanation**
- **Time & Space Complexity Analysis**
- **Sample Input & Output**
- **Executable `main()` with Java `assert` Verification** (automatically compiled and executed on every push/PR via GitHub Actions).

---

## Topic Index (13 Categories · 26 Solutions)

| # | Category | Solutions | Key Techniques |
| :-: | :--- | :--- | :--- |
| 01 | **Arrays** | [TwoSum.java](01-arrays/TwoSum.java), [MaximumSubarrayKadane.java](01-arrays/MaximumSubarrayKadane.java) | HashMap complement lookup, Kadane's algorithm |
| 02 | **Strings** | [ValidAnagram.java](02-strings/ValidAnagram.java), [LongestSubstringWithoutRepeating.java](02-strings/LongestSubstringWithoutRepeating.java) | Fixed frequency array, sliding window |
| 03 | **Searching** | [BinarySearch.java](03-searching/BinarySearch.java), [SearchInRotatedSortedArray.java](03-searching/SearchInRotatedSortedArray.java) | Overflow-safe binary search, rotated half elimination |
| 04 | **Sorting** | [MergeSort.java](04-sorting/MergeSort.java), [QuickSort.java](04-sorting/QuickSort.java) | Divide & conquer, stable merge, in-place partitioning |
| 05 | **Linked Lists** | [ReverseLinkedList.java](05-linked-lists/ReverseLinkedList.java), [DetectCycleFloyd.java](05-linked-lists/DetectCycleFloyd.java) | In-place pointer reversal, Floyd's slow/fast pointers |
| 06 | **Stacks** | [ValidParentheses.java](06-stacks/ValidParentheses.java), [NextGreaterElement.java](06-stacks/NextGreaterElement.java) | Bracket matching, monotonic stack |
| 07 | **Queues** | [CircularQueue.java](07-queues/CircularQueue.java), [QueueUsingTwoStacks.java](07-queues/QueueUsingTwoStacks.java) | Modular ring buffer, amortized O(1) two-stack queue |
| 08 | **Trees** | [BinaryTreeLevelOrderTraversal.java](08-trees/BinaryTreeLevelOrderTraversal.java), [MaximumDepthOfBinaryTree.java](08-trees/MaximumDepthOfBinaryTree.java) | BFS level traversal, post-order DFS recursion |
| 09 | **Binary Search Trees** | [ValidateBST.java](09-binary-search-trees/ValidateBST.java), [LowestCommonAncestorBST.java](09-binary-search-trees/LowestCommonAncestorBST.java) | Range-bounded validation, BST split-point traversal |
| 10 | **Graphs** | [GraphBfsDfs.java](10-graphs/GraphBfsDfs.java), [DijkstraShortestPath.java](10-graphs/DijkstraShortestPath.java) | Adjacency-list BFS/DFS, PriorityQueue Dijkstra |
| 11 | **Dynamic Programming** | [ClimbingStairs.java](11-dynamic-programming/ClimbingStairs.java), [ZeroOneKnapsack.java](11-dynamic-programming/ZeroOneKnapsack.java) | Rolling-state 1D DP, backward-capacity 0/1 Knapsack |
| 12 | **Recursion** | [PowerOfNumberFastExp.java](12-recursion/PowerOfNumberFastExp.java), [TowerOfHanoi.java](12-recursion/TowerOfHanoi.java) | Binary exponentiation, classical divide-and-conquer |
| 13 | **Backtracking** | [GenerateSubsets.java](13-backtracking/GenerateSubsets.java), [NQueens.java](13-backtracking/NQueens.java) | Subset tree exploration, O(1) diagonal-pruned N-Queens |

---

## Compile & Run Locally

### Prerequisites
- Java Development Kit (**JDK 17+**)

### Run a Single Solution
```bash
javac -d build 01-arrays/TwoSum.java
java -ea -cp build TwoSum
```

### Compile & Verify All 26 Solutions
```bash
mkdir -p build
for file in $(find . -path './build' -prune -o -name '*.java' -print | sort); do
  cls=$(basename "$file" .java)
  rm -rf build/*
  javac -d build "$file"
  java -ea -cp build "$cls"
done
```

---

## License

This repository is licensed under the [MIT License](LICENSE).
