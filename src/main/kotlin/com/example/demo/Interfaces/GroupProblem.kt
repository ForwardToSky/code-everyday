package com.example.demo.Interfaces

interface GroupProblem {
    // Q1 – Find Maximum Number
    fun findMaximum(nums: List<Int>): Int

    // Q2 – Count Vowels
    fun countVowels(input: String): Int

    // Q3 – Palindrome Number
    fun isPalindromeNumber(number: Int): Boolean

    // Q4 – Remove Duplicates
    fun removeDuplicates(nums: List<Int>): List<Int>

    // Q5 – Sum of Digits
    fun sumOfDigits(number: Int): Int
}