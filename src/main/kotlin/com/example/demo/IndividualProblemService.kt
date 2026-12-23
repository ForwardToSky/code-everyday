package com.example.demo

import com.example.demo.Interfaces.IndividualProblem

class IndividualProblemService() : IndividualProblem {
    override fun twoSum(nums: List<Int>, target: Int): List<Int> {
       return nums
    }

    override fun reverseString(input: String): String {
       return ""
    }

    override fun containsDuplicate(nums: List<Int>): Boolean {
       return false
    }

    override fun fizzBuzz(n: Int): List<String> {
       return listOf("","") 
    }
}
