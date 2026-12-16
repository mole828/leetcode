package p3738

import kotlin.math.max

/*
 * @lc app=leetcode id=3738 lang=kotlin
 *
 * [3738] Longest Non-Decreasing Subarray After Replacing at Most One Element
 *
 * https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/description/
 *
 * algorithms
 * Medium (22.62%)
 * Likes:    134
 * Dislikes: 10
 * Total Accepted:    22.9K
 * Total Submissions: 83.7K
 * Testcase Example:  '[1,2,3,1,2]'
 *
 * You are given an integer array nums.
 * 
 * You are allowed to replace at most one element in the array with any other
 * integer value of your choice.
 * 
 * Return the length of the longest non-decreasing subarray that can be
 * obtained after performing at most one replacement.
 * 
 * An array is said to be non-decreasing if each element is greater than or
 * equal to its previous one (if it exists).
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: nums = [1,2,3,1,2]
 * 
 * Output: 4
 * 
 * Explanation:
 * 
 * Replacing nums[3] = 1 with 3 gives the array [1, 2, 3, 3, 2].
 * 
 * The longest non-decreasing subarray is [1, 2, 3, 3], which has a length of
 * 4.
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: nums = [2,2,2,2,2]
 * 
 * Output: 5
 * 
 * Explanation:
 * 
 * All elements in nums are equal, so it is already non-decreasing and the
 * entire nums forms a subarray of length 5.
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= nums.length <= 10^5
 * -10^9 <= nums[i] <= 10^9​​​​​​​
 * 
 * 
 */

// @lc code=start
class Solution {
    fun longestSubarray(nums: IntArray): Int {
        val n = nums.size
        val suffix = IntArray(n) { 1 }
        for (i in n-2 downTo 0) 
            if (nums[i] <= nums[i+1]) suffix[i] = suffix[i+1] + 1
        
        var best = 1
        var left = 0
        for (i in 0 until n) {
            val right = if (i+1<n) suffix[i+1] else 0
            best = max(best, 1 + max(left,right))
            if (left > 0 && right > 0 && nums[i-1]<=nums[i+1]) 
                best = max(best, left+right+1)

            if (i > 0 && nums[i-1] <= nums[i])
                left += 1
            else
                left = 1
        }
        return best
    }
}
// @lc code=end

