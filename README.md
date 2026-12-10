# Java Programming Practice

A collection of 21 standalone Java programs for beginner-to-intermediate placement preparation.

## Topics covered

1. Palindrome check
2. Reverse a string
3. Anagram check
4. Character frequency using `LinkedHashMap`
5. Second largest distinct element
6. Find duplicate elements using `HashSet`
7. Two Sum using `HashMap`
8. Maximum subarray sum (Kadane's algorithm)
9. Stock buy-and-sell maximum profit
10. Product of array except self
11. Move zeroes to the end
12. Merge two sorted arrays
13. Binary search
14. Bubble sort
15. Factorial
16. Fibonacci series
17. Prime number check
18. Greatest common divisor (Euclidean algorithm)
19. Valid parentheses using a stack
20. Longest substring without repeating characters
21. Count vowels



## How to run

Install a JDK (Java 17 or later is recommended), open a terminal in this folder, and run:

```bash
javac TwoSum.java
java TwoSum
```

Replace `TwoSum` with the class name you want to run. Each file is independent and has its own `main` method.

## Sample test cases

### TwoSum
Input:
```text
4
2 7 11 15
9
```
Output:
```text
Indices: 0, 1
```

### MaximumSubarraySum
Input:
```text
5
1 2 3 4 5
```
Output:
```text
Maximum subarray sum: 15
```

### PalindromeCheck
Input:
```text
Madam
```
Output:
```text
Palindrome
```

### StockBuySell
Input:
```text
6
7 1 5 3 6 4
```
Output:
```text
Maximum profit: 5
```

### ValidParentheses
Input:
```text
{[()]}
```
Output:
```text
Valid
```

## Complexity notes

| Program / approach | Time complexity | Extra space |
|---|---:|---:|
| Palindrome check | O(n) | O(n) for cleaned string |
| Reverse string | O(n) | O(n) |
| Anagram check | O(n log n) | O(n) |
| Character frequency | O(n) average | O(k) |
| Second largest | O(n) | O(1) |
| Find duplicates | O(n) average | O(n) |
| Two Sum | O(n) average | O(n) |
| Maximum subarray sum | O(n) | O(1) |
| Stock buy and sell | O(n) | O(1) |
| Product except self | O(n) | O(1) auxiliary (excluding output) |
| Move zeroes | O(n) | O(1) |
| Merge sorted arrays | O(n + m) | O(n + m) |
| Binary search | O(log n) | O(1) |
| Bubble sort | O(n²) worst case | O(1) |
| Factorial | O(n) | O(1) |
| Fibonacci | O(n) | O(1) |
| Prime check | O(√n) | O(1) |
| GCD | O(log(min(a,b))) | O(1) |
| Valid parentheses | O(n) | O(n) |
| Longest substring without repeats | O(n) average | O(k) |
| Count vowels | O(n) | O(1) |

## Before sharing this repository in a job application

- Run each program yourself and understand the logic.
- Add your own comments or improvements where useful.
- Be prepared to explain the approach, edge cases, and time complexity.
- Upload this folder to a GitHub repository you own. Do not claim it is uploaded until you have actually pushed it to GitHub.

## Suggested GitHub repository description

`Java solutions to common coding and problem-solving questions for placement preparation, covering arrays, strings, HashMap, stack, searching, sorting, and basic mathematics.`
