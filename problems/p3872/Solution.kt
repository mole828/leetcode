package p3872

/*
 * @lc app=leetcode id=3872 lang=kotlin
 *
 * [3872] Longest Arithmetic Sequence After Changing At Most One Element
 *
 * https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/description/
 *
 * algorithms
 * Medium (21.56%)
 * Likes:    139
 * Dislikes: 17
 * Total Accepted:    15.2K
 * Total Submissions: 60.2K
 * Testcase Example:  '[9,7,5,10,1]'
 *
 * You are given an integer array nums.
 * 
 * A subarray is arithmetic if the difference between consecutive elements in
 * the subarray is constant.
 * 
 * You can replace at most one element in nums with any integer. Then, you
 * select an arithmetic subarray from nums.
 * 
 * Return an integer denoting the maximum length of the arithmetic subarray you
 * can select.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: nums = [9,7,5,10,1]
 * 
 * Output: 5
 * 
 * Explanation:
 * 
 * 
 * Replace nums[3] = 10 with 3. The array becomes [9, 7, 5, 3, 1].
 * Select the subarray [9, 7, 5, 3, 1], which is arithmetic because consecutive
 * elements have a common difference of -2.
 * 
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: nums = [1,2,6,7]
 * 
 * Output: 3
 * 
 * Explanation:
 * 
 * 
 * Replace nums[0] = 1 with -2. The array becomes [-2, 2, 6, 7].
 * Select the subarray [-2, 2, 6, 7], which is arithmetic because consecutive
 * elements have a common difference of 4.
 * 
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 4 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^5
 * 
 * 
 */

// @lc code=start
class Solution {
    private fun calcEndingLengths(nums: IntArray): IntArray {
        val n = nums.size
        val endingLengths = IntArray(n)
        endingLengths[0] = 1
        endingLengths[1] = 2
        for (i in 2 until n) {
            endingLengths[i] = if (nums[i - 2] + nums[i] == nums[i - 1] * 2) {
                endingLengths[i - 1] + 1
            } else {
                2
            }
        }
        return endingLengths
    }

    fun longestArithmetic(nums: IntArray): Int {
        val n = nums.size
        val endingLengths = calcEndingLengths(nums)
        var maxLength = endingLengths.max() + 1
        if (maxLength >= n) return n

        val startingLengths = calcEndingLengths(nums.reversedArray()).reversedArray()

        for (i in 1 until n - 1) {
            val doubleDiff = nums[i + 1] - nums[i - 1]
            if (doubleDiff % 2 != 0) continue

            val targetDiff = doubleDiff / 2
            val canConnectLeft = i > 1 && nums[i - 1] - nums[i - 2] == targetDiff
            val canConnectRight = i + 2 < n && nums[i + 2] - nums[i + 1] == targetDiff

            val candidate = when {
                canConnectLeft && canConnectRight -> endingLengths[i - 1] + 1 + startingLengths[i + 1]
                canConnectLeft -> endingLengths[i - 1] + 2
                canConnectRight -> startingLengths[i + 1] + 2
                else -> 0
            }
            maxLength = maxOf(maxLength, candidate)
        }

        return maxLength
    }
}
// @lc code=end

