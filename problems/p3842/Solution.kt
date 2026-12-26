package p3842

/*
 * @lc app=leetcode id=3842 lang=kotlin
 *
 * [3842] Toggle Light Bulbs
 *
 * https://leetcode.com/problems/toggle-light-bulbs/description/
 *
 * algorithms
 * Easy (71.96%)
 * Likes:    111
 * Dislikes: 4
 * Total Accepted:    84K
 * Total Submissions: 113.8K
 * Testcase Example:  '[10,30,20,10]'
 *
 * You are given an array bulbs of integers between 1 and 100.
 * 
 * There are 100 light bulbs numbered from 1 to 100. All of them are switched
 * off initially.
 * 
 * For each element bulbs[i] in the array bulbs:
 * 
 * 
 * If the bulbs[i]^th light bulb is currently off, switch it on.
 * Otherwise, switch it off.
 * 
 * 
 * Return the list of integers denoting the light bulbs that are on in the end,
 * sorted in ascending order. If no bulb is on, return an empty list.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: bulbs = [10,30,20,10]
 * 
 * Output: [20,30]
 * 
 * Explanation:
 * 
 * 
 * The bulbs[0] = 10^th light bulb is currently off. We switch it on.
 * The bulbs[1] = 30^th light bulb is currently off. We switch it on.
 * The bulbs[2] = 20^th light bulb is currently off. We switch it on.
 * The bulbs[3] = 10^th light bulb is currently on. We switch it off.
 * In the end, the 20^th and the 30^th light bulbs are on.
 * 
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: bulbs = [100,100]
 * 
 * Output: []
 * 
 * Explanation:
 * 
 * 
 * The bulbs[0] = 100^th light bulb is currently off. We switch it on.
 * The bulbs[1] = 100^th light bulb is currently on. We switch it off.
 * In the end, no light bulb is on.
 * 
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= bulbs.length <= 100
 * 1 <= bulbs[i] <= 100
 * 
 * 
 */

// @lc code=start
class Solution {
    fun toggleLightBulbs(bulbs: List<Int>): List<Int> {
        val arr = BooleanArray(101)
        bulbs.forEach { arr[it] = !arr[it] }
        return arr.withIndex().filter { it.value }.map { it.index }
    }
}
// @lc code=end

