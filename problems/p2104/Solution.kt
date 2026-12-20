package p2104

/*
 * @lc app=leetcode id=2104 lang=kotlin
 *
 * [2104] Sum of Subarray Ranges
 *
 * https://leetcode.com/problems/sum-of-subarray-ranges/description/
 *
 * algorithms
 * Medium (61.89%)
 * Likes:    3265
 * Dislikes: 153
 * Total Accepted:    290.7K
 * Total Submissions: 459.8K
 * Testcase Example:  '[1,2,3]'
 *
 * You are given an integer array nums. The range of a subarray of nums is the
 * difference between the largest and smallest element in the subarray.
 * 
 * Return the sum of all subarray ranges of nums.
 * 
 * A subarray is a contiguous non-empty sequence of elements within an
 * array.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: nums = [1,2,3]
 * Output: 4
 * Explanation: The 6 subarrays of nums are the following:
 * [1], range = largest - smallest = 1 - 1 = 0 
 * [2], range = 2 - 2 = 0
 * [3], range = 3 - 3 = 0
 * [1,2], range = 2 - 1 = 1
 * [2,3], range = 3 - 2 = 1
 * [1,2,3], range = 3 - 1 = 2
 * So the sum of all ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
 * 
 * Example 2:
 * 
 * 
 * Input: nums = [1,3,3]
 * Output: 4
 * Explanation: The 6 subarrays of nums are the following:
 * [1], range = largest - smallest = 1 - 1 = 0
 * [3], range = 3 - 3 = 0
 * [3], range = 3 - 3 = 0
 * [1,3], range = 3 - 1 = 2
 * [3,3], range = 3 - 3 = 0
 * [1,3,3], range = 3 - 1 = 2
 * So the sum of all ranges is 0 + 0 + 0 + 2 + 0 + 2 = 4.
 * 
 * 
 * Example 3:
 * 
 * 
 * Input: nums = [4,-2,-3,4,1]
 * Output: 59
 * Explanation: The sum of all subarray ranges of nums is 59.
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= nums.length <= 1000
 * -10^9 <= nums[i] <= 10^9
 * 
 * 
 * 
 * Follow-up: Could you find a solution with O(n) time complexity?
 * 
 */

// @lc code=start
class Solution {
    fun subArrayRanges(nums: IntArray): Long =
        sumContributions(nums) { top, curr -> top <= curr } -
            sumContributions(nums) { top, curr -> top >= curr }

    private fun sumContributions(nums: IntArray, shouldPop: (Int, Int) -> Boolean): Long {
        val n = nums.size
        val stack = ArrayDeque<Int>()
        var sum = 0L

        for (i in 0..n) {
            while (stack.isNotEmpty() && (i == n || shouldPop(nums[stack.last()], nums[i]))) {
                val mid = stack.removeLast()
                val left = stack.lastOrNull() ?: -1
                sum += nums[mid].toLong() * (mid - left) * (i - mid)
            }
            if (i < n) stack.addLast(i)
        }

        return sum
    }
}
// @lc code=end

