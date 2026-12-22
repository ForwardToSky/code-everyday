package com.example.demo

import com.example.demo.Interfaces.GroupProblem
import kotlin.math.abs

class GroupProblemService() : GroupProblem {
    override fun findMaximum(numbers: List<Int>): Int {
        require(numbers.isNotEmpty()) { "List must not be empty" }
        return numbers.max()
    }

    override fun countVowels(input: String): Int {
        val vowels = setOf('a', 'e', 'i', 'o', 'u')
        return input.count { it.lowercaseChar() in vowels }
    }

    override fun isPalindromeNumber(number: Int): Boolean {
        if (number < 0) return false
        val s = number.toString()
        return s == s.reversed()
    }

    override fun removeDuplicates(items: List<Int>): List<Int> {
        return items.distinct()
    }

    override fun sumOfDigits(number: Int): Int {
        var n = abs(number)
        var sum = 0
        while (n > 0) {
            sum += n % 10
            n /= 10
        }
        return sum
    }
}