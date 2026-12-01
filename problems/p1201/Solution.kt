package p1201

/*
 * @lc app=leetcode id=1201 lang=kotlin
 *
 * [1201] Ugly Number III
 *
 * https://leetcode.com/problems/ugly-number-iii/description/
 *
 * algorithms
 * Medium (32.07%)
 * Likes:    1360
 * Dislikes: 521
 * Total Accepted:    49.3K
 * Total Submissions: 150.9K
 * Testcase Example:  '3\n2\n3\n5'
 *
 * An ugly number is a positive integer that is divisible by a, b, or c.
 * 
 * Given four integers n, a, b, and c, return the n^th ugly number.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: n = 3, a = 2, b = 3, c = 5
 * Output: 4
 * Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3^rd is
 * 4.
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: n = 4, a = 2, b = 3, c = 4
 * Output: 6
 * Explanation: The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4^th is
 * 6.
 * 
 * 
 * Example 3:
 * 
 * 
 * Input: n = 5, a = 2, b = 11, c = 13
 * Output: 10
 * Explanation: The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5^th is
 * 10.
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= n, a, b, c <= 10^9
 * 1 <= a * b * c <= 10^18
 * It is guaranteed that the result will be in range [1, 2 * 10^9].
 * 
 * 
 */

// @lc code=start
class Solution {
    fun nthUglyNumber(n: Int, a: Int, b: Int, c: Int): Int {
        val la = a.toLong()
        val lb = b.toLong()
        val lc = c.toLong()
        val ab = lcm(la,lb)
        val ac = lcm(la,lc)
        val bc = lcm(lb,lc)
        val abc = lcm(ab,lc)

        var left = 1L
        var right = minOf(2_000_000_000L, minOf(la,lb,lc)*n)

        while (left < right) {
            val mid = left + (right - left)/2
            val count = mid / la + mid / lb + mid / lc - 
                mid / ab - mid / ac - mid / bc +
                mid / abc
            if (count < n) {
                left = mid + 1
            } else {
                right = mid
            }
        }

        return left.toInt()
    }

    private fun gcd(x: Long, y: Long): Long {
        var a = x
        var b = y
        while (b != 0L) {
            val t = a % b
            a = b
            b = t
        }
        return a
    }
    private fun lcm(x: Long, y: Long) = x / gcd(x,y) * y
}
// @lc code=end

