# Programming Assessment
## Instructions

1. Answer all four questions.
2. Write a function or program that solves each problem. Do not hardcode the sample outputs.
3. Your solution must work for the test cases provided and other valid inputs.
4. Each question is worth 5 marks. Each test case is worth 1 mark.

---

# Question 1 – Two Sum

**Difficulty:** Easy  
**Topic:** Array  
**Marks:** 5

## Problem Description

Given an array of integers `nums` and an integer `target`, return the indices of the two numbers such that they add up to `target`.

You may assume that each input has exactly one solution, and you may not use the same element twice.

## Examples

**Example 1**

```text
Input:
nums = [2, 7, 11, 15]
target = 9

Output:
[0, 1]
```

**Example 2**

```text
Input:
nums = [3, 2, 4]
target = 6

Output:
[1, 2]
```

## Test Cases (5 Marks)

| Test Case | Input | Expected Output | Marks |
|---|---|---|---:|
| 1 | `nums = [2, 7, 11, 15], target = 9` | `[0, 1]` | 1 |
| 2 | `nums = [3, 2, 4], target = 6` | `[1, 2]` | 1 |
| 3 | `nums = [3, 3], target = 6` | `[0, 1]` | 1 |
| 4 | `nums = [1, 5, 8, 10], target = 13` | `[1, 2]` | 1 |
| 5 | `nums = [0, 4, 3, 0], target = 0` | `[0, 3]` | 1 |

**Student's Answer:**

```java
// Write your solution here
```

---

# Question 2 – Reverse String

**Difficulty:** Easy  
**Topic:** String  
**Marks:** 5

## Problem Description

Write a function that reverses a given string.

You must reverse the string without using a built-in reverse function.

## Examples

**Example 1**

```text
Input:
"hello"

Output:
"olleh"
```

**Example 2**

```text
Input:
"Java"

Output:
"avaJ"
```

## Test Cases (5 Marks)

| Test Case | Input | Expected Output | Marks |
|---|---|---|---:|
| 1 | `"hello"` | `"olleh"` | 1 |
| 2 | `"Java"` | `"avaJ"` | 1 |
| 3 | `"a"` | `"a"` | 1 |
| 4 | `"12345"` | `"54321"` | 1 |
| 5 | `" "` (one space) | `" "` (one space) | 1 |

**Student's Answer:**

```java
// Write your solution here
```

---

# Question 3 – Contains Duplicate

**Difficulty:** Easy  
**Topic:** Array / Loop  
**Marks:** 5

## Problem Description

Given an integer array `nums`, return `true` if any value appears at least twice in the array.

Return `false` if every element is distinct.

## Examples

**Example 1**

```text
Input:
nums = [1, 2, 3, 1]

Output:
true
```

**Example 2**

```text
Input:
nums = [1, 2, 3, 4]

Output:
false
```

## Test Cases (5 Marks)

| Test Case | Input | Expected Output | Marks |
|---|---|---|---:|
| 1 | `[1, 2, 3, 1]` | `true` | 1 |
| 2 | `[1, 2, 3, 4]` | `false` | 1 |
| 3 | `[1, 1, 1, 1]` | `true` | 1 |
| 4 | `[5]` | `false` | 1 |
| 5 | `[0, 0]` | `true` | 1 |

**Student's Answer:**

```java
// Write your solution here
```

---

# Question 4 – Fizz Buzz

**Difficulty:** Easy  
**Topic:** Conditional / Loop  
**Marks:** 5

## Problem Description

Given an integer `n`, return a list of strings representing the numbers from `1` to `n`.

For each number:

- If the number is divisible by both 3 and 5, output `"FizzBuzz"`.
- If the number is divisible by 3, output `"Fizz"`.
- If the number is divisible by 5, output `"Buzz"`.
- Otherwise, output the number converted to a string.

## Examples

**Example 1**

```text
Input:
n = 5

Output:
["1", "2", "Fizz", "4", "Buzz"]
```

**Example 2**

```text
Input:
n = 15

Output:
["1", "2", "Fizz", "4", "Buzz",
 "Fizz", "7", "8", "Fizz", "Buzz",
 "11", "Fizz", "13", "14", "FizzBuzz"]
```

## Test Cases (5 Marks)

| Test Case | Input | Expected Output | Marks |
|---|---|---|---:|
| 1 | `n = 3` | `["1", "2", "Fizz"]` | 1 |
| 2 | `n = 5` | `["1", "2", "Fizz", "4", "Buzz"]` | 1 |
| 3 | `n = 15` | Standard FizzBuzz sequence from 1 to 15 | 1 |
| 4 | `n = 1` | `["1"]` | 1 |
| 5 | `n = 30` | Standard FizzBuzz sequence from 1 to 30 | 1 |

**Student's Answer:**

```java
// Write your solution here
```

---

# Assessment Summary

| Question | Topic | Marks |
|---|---|---:|
| Q1 – Two Sum | Array | 5 |
| Q2 – Reverse String | String | 5 |
| Q3 – Contains Duplicate | Array / Loop | 5 |
| Q4 – Fizz Buzz | Conditional / Loop | 5 |
| **TOTAL** | | **20** |

## Marking Scheme

Each test case is worth 1 mark. Award the mark when the student's solution produces the expected output for that test case.

**Maximum Score: 20 Marks**
