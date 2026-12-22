package com.example.demo

import com.example.demo.Interfaces.IndividualProblem

class IndividualProblemService() : IndividualProblem {
    override fun twoSum(nums: List<Int>, target: Int): List<Int> {
        val seen = HashMap<Int, Int>(nums.size)
        for (i in nums.indices) {
            val complement = target - nums[i]
            val complementIndex = seen[complement]
            if (complementIndex != null) {
                return listOf(complementIndex, i)
            }
            seen[nums[i]] = i
        }
        return emptyList()
    }

    override fun reverseString(input: String): String {
        return input.reversed()
    }

    override fun containsDuplicate(nums: List<Int>): Boolean {
        val seen = HashSet<Int>(nums.size)
        for (num in nums) {
            if (!seen.add(num)) {
                return true
            }
        }
        return false
    }

    override fun fizzBuzz(n: Int): List<String> {
        if (n <= 0) return emptyList()
        return (1..n).map { i ->
            when {
                i % 15 == 0 -> "FizzBuzz"
                i % 3 == 0 -> "Fizz"
                i % 5 == 0 -> "Buzz"
                else -> i.toString()
            }
        }
    }
}