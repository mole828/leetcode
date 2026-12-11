package p3983

/*
 * @lc app=leetcode id=3983 lang=kotlin
 *
 * [3983] Subsequence After One Replacement
 *
 * https://leetcode.com/problems/subsequence-after-one-replacement/description/
 *
 * algorithms
 * Medium (21.57%)
 * Likes:    138
 * Dislikes: 27
 * Total Accepted:    29.1K
 * Total Submissions: 118.9K
 * Testcase Example:  '"cat"\n"chat"'
 *
 * You are given two strings s and t consisting of lowercase English letters.
 * 
 * You may choose at most one index in s and replace the character at that
 * index with any lowercase English letter.
 * 
 * Return true if it is possible to make s a subsequence of t; otherwise,
 * return false.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: s = "cat", t = "chat"
 * 
 * Output: true
 * 
 * Explanation:
 * 
 * 
 * Replace s[1] from 'a' to 'h'. The resulting string is "cht".
 * "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in
 * order.
 * 
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: s = "plane", t = "apple"
 * 
 * Output: false
 * 
 * Explanation:
 * 
 * 
 * The characters 'p', 'l', and 'e' can be matched in t, but the remaining
 * characters cannot be matched while preserving the required order.
 * Even after replacing any one character in s, it is impossible to make s a
 * subsequence of t.
 * 
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= s.length, t.length <= 10^5
 * s and t consist only of lowercase English letters.
 * 
 * 
 */

// @lc code=start
class Solution {
    fun canMakeSubsequence(s: String, t: String): Boolean {
        val n = s.length
        val m = t.length
        val suf = IntArray(m + 1)
        suf[m] = n
        var j = n
        for (i in m-1 downTo 0) {
            if (s[j-1] == t[i]) {
                j -= 1
                if (j == 0) return true
            }
            suf[i] = j
        }

        var pre = -1
        t.forEachIndexed { i, ch ->
            if (pre + 2 == suf[i+1]) return true
            if (s[pre+1] == ch) pre += 1
        }

        return false
    }
}
// @lc code=end

