# DSA Java Solutions

A structured, CI-verified collection of **Data Structures and Algorithms** implementations in **Java**, organized across **all 20 core CS interview topics** and grouped by difficulty (**Easy / Medium / Hard**) for 2027 Software Engineering placement preparation.

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Topics](https://img.shields.io/badge/Topics-20_Categories-1F2937?style=flat-square)
![Solutions](https://img.shields.io/badge/Verified_Solutions-51-22C55E?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)
![CI](https://github.com/Dileep-4321/dsa-java-solutions/actions/workflows/ci.yml/badge.svg)

---

## Standards Enforced for Every Solution

- Standalone, clean, idiomatic Java class (`JDK 17+`)
- Problem statement, approach, algorithm explanation, time & space complexity, edge cases, and sample I/O
- Executable `main()` with Java `assert` verification — automatically compiled and run (`javac` + `java -ea`) in GitHub Actions on every push and pull request

---

## Topic Index (20 Categories · 51 Verified Solutions)

| # | Category | Easy | Medium | Hard |
| :-: | :--- | :--- | :--- | :--- |
| 01 | **Arrays** | [TwoSum](01-arrays/TwoSum.java) | [MaximumSubarrayKadane](01-arrays/MaximumSubarrayKadane.java), [ProductOfArrayExceptSelf](01-arrays/ProductOfArrayExceptSelf.java) | — |
| 02 | **Strings** | [ValidAnagram](02-strings/ValidAnagram.java) | [LongestSubstringWithoutRepeating](02-strings/LongestSubstringWithoutRepeating.java) | — |
| 03 | **Searching** | [BinarySearch](03-searching/BinarySearch.java) | [SearchInRotatedSortedArray](03-searching/SearchInRotatedSortedArray.java) | — |
| 04 | **Sorting** | — | [MergeSort](04-sorting/MergeSort.java), [QuickSort](04-sorting/QuickSort.java) | — |
| 05 | **Linked Lists** | [ReverseLinkedList](05-linked-lists/ReverseLinkedList.java), [DetectCycleFloyd](05-linked-lists/DetectCycleFloyd.java), [MergeTwoSortedLists](05-linked-lists/MergeTwoSortedLists.java) | — | — |
| 06 | **Stacks** | [ValidParentheses](06-stacks/ValidParentheses.java) | [NextGreaterElement](06-stacks/NextGreaterElement.java) | [LargestRectangleInHistogram](06-stacks/LargestRectangleInHistogram.java) |
| 07 | **Queues** | [QueueUsingTwoStacks](07-queues/QueueUsingTwoStacks.java) | [CircularQueue](07-queues/CircularQueue.java) | — |
| 08 | **Trees** | [MaximumDepthOfBinaryTree](08-trees/MaximumDepthOfBinaryTree.java) | [BinaryTreeLevelOrderTraversal](08-trees/BinaryTreeLevelOrderTraversal.java) | — |
| 09 | **Binary Search Trees** | — | [ValidateBST](09-binary-search-trees/ValidateBST.java), [LowestCommonAncestorBST](09-binary-search-trees/LowestCommonAncestorBST.java) | — |
| 10 | **Graphs** | — | [GraphBfsDfs](10-graphs/GraphBfsDfs.java), [DijkstraShortestPath](10-graphs/DijkstraShortestPath.java), [CourseScheduleTopologicalSort](10-graphs/CourseScheduleTopologicalSort.java) | — |
| 11 | **Dynamic Programming** | [ClimbingStairs](11-dynamic-programming/ClimbingStairs.java) | [ZeroOneKnapsack](11-dynamic-programming/ZeroOneKnapsack.java), [LongestCommonSubsequence](11-dynamic-programming/LongestCommonSubsequence.java) | — |
| 12 | **Recursion** | — | [PowerOfNumberFastExp](12-recursion/PowerOfNumberFastExp.java), [TowerOfHanoi](12-recursion/TowerOfHanoi.java) | — |
| 13 | **Backtracking** | — | [GenerateSubsets](13-backtracking/GenerateSubsets.java) | [NQueens](13-backtracking/NQueens.java) |
| 14 | **Greedy Algorithms** | — | [ActivitySelection](14-greedy-algorithms/ActivitySelection.java), [JumpGame](14-greedy-algorithms/JumpGame.java), [FractionalKnapsack](14-greedy-algorithms/FractionalKnapsack.java) | — |
| 15 | **Hashing** | — | [GroupAnagrams](15-hashing/GroupAnagrams.java), [LongestConsecutiveSequence](15-hashing/LongestConsecutiveSequence.java), [SubarraySumEqualsK](15-hashing/SubarraySumEqualsK.java) | — |
| 16 | **Heaps & Priority Queues** | — | [KthLargestElement](16-heaps-and-priority-queues/KthLargestElement.java), [TopKFrequentElements](16-heaps-and-priority-queues/TopKFrequentElements.java) | [MergeKSortedLists](16-heaps-and-priority-queues/MergeKSortedLists.java) |
| 17 | **Bit Manipulation** | [SingleNumberXOR](17-bit-manipulation/SingleNumberXOR.java), [CountingBits](17-bit-manipulation/CountingBits.java), [PowerOfTwoAndSetBits](17-bit-manipulation/PowerOfTwoAndSetBits.java) | — | — |
| 18 | **Sliding Window** | [MaxSumSubarrayOfSizeK](18-sliding-window/MaxSumSubarrayOfSizeK.java) | [MinimumSizeSubarraySum](18-sliding-window/MinimumSizeSubarraySum.java) | [MinimumWindowSubstring](18-sliding-window/MinimumWindowSubstring.java) |
| 19 | **Two Pointers** | — | [ContainerWithMostWater](19-two-pointers/ContainerWithMostWater.java), [ThreeSum](19-two-pointers/ThreeSum.java) | [TrappingRainWater](19-two-pointers/TrappingRainWater.java) |
| 20 | **Tries** | — | [ImplementTriePrefixTree](20-tries/ImplementTriePrefixTree.java) | [WordSearchTrie](20-tries/WordSearchTrie.java) |

---

## Compile & Verify All 51 Solutions Locally

```bash
for file in $(find . -path './build' -prune -o -name '*.java' -print | sort); do
  cls=$(basename "$file" .java)
  rm -rf build && mkdir -p build
  javac -d build "$file"
  java -ea -cp build "$cls"
done
```

---

## License

This repository is licensed under the [MIT License](LICENSE).
