package com.example.demo.Interfaces

interface IndividualProblem {
    // Question 1 – Two Sum
    fun twoSum(nums: List<Int>, target: Int): List<Int>

    // Question 2 – Reverse String
    fun reverseString(input: String): String

    // Question 3 – Contains Duplicate
    fun containsDuplicate(nums: List<Int>): Boolean

    // Question 4 – Fizz Buzz
    fun fizzBuzz(n: Int): List<String>
}