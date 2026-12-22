# Kotlin Coding Practice Questions

Implement each of the following methods according to the specifications and edge cases below.

---

## 1. `findMaximum(nums: List<Int>): Int`
Find and return the largest integer in `nums`.

- **Input:** `nums: List<Int>`
- **Output:** `Int` — the maximum value in the list.
- **Examples:**
  - `[3, 9, 1, 4]` → `9`
  - `[-10, -3, -25]` → `-3`
  - `[42]` → `42`
- **Edge cases to consider:** Empty list (decide whether to throw `NoSuchElementException` / `IllegalArgumentException` or match your test suite's expectation), negative numbers, duplicate maximums.

---

## 2. `countVowels(input: String): Int`
Count the number of English vowels (`a`, `e`, `i`, `o`, `u`) in `input`.

- **Input:** `input: String`
- **Output:** `Int` — total vowel count.
- **Examples:**
  - `"Kotlin"` → `2` (`o`, `i`)
  - `"AEIOU"` → `5`
  - `"rhythm"` → `0`
- **Edge cases to consider:** Case sensitivity (`A`/`a`), empty strings, accented characters or `'y'` (clarify whether `'y'` counts).

---

## 3. `isPalindromeNumber(number: Int): Boolean`
Determine whether `number` reads the same forward and backward.

- **Input:** `number: Int`
- **Output:** `Boolean` — `true` if `number` is a palindrome, otherwise `false`.
- **Examples:**
  - `121` → `true`
  - `-121` → `false`
  - `10` → `false`
  - `0` → `true`
- **Edge cases to consider:** Negative numbers, trailing zeros (e.g., `120`), single-digit numbers, integer overflow if reversing digits mathematically.

---

## 4. `removeDuplicates(nums: List<Int>): List<Int>`
Return a list containing the unique elements from `nums`.

- **Input:** `nums: List<Int>`
- **Output:** `List<Int>` — elements without duplicates.
- **Examples:**
  - `[1, 2, 2, 3, 1, 4]` → `[1, 2, 3, 4]`
  - `[]` → `[]`
- **Edge cases to consider:** Preserving first-seen order vs. sorting, empty lists, all-identical elements, negative numbers.

---

## 5. `sumOfDigits(number: Int): Int`
Calculate the sum of the base-10 digits of `number`.

- **Input:** `number: Int`
- **Output:** `Int` — sum of digits.
- **Examples:**
  - `1234` → `10`
  - `0` → `0`
  - `-456` → `15` (verify whether negative sign should be ignored or handled differently)
- **Edge cases to consider:** Negative numbers, `Int.MIN_VALUE` (overflow if doing `-number` directly), single-digit values.
