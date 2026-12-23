package p2262

/*
 * @lc app=leetcode id=2262 lang=kotlin
 *
 * [2262] Total Appeal of A String
 *
 * https://leetcode.com/problems/total-appeal-of-a-string/description/
 *
 * algorithms
 * Hard (56.60%)
 * Likes:    1265
 * Dislikes: 35
 * Total Accepted:    54K
 * Total Submissions: 92.3K
 * Testcase Example:  '"abbca"'
 *
 * The appeal of a string is the number of distinct characters found in the
 * string.
 * 
 * 
 * For example, the appeal of "abbca" is 3 because it has 3 distinct
 * characters: 'a', 'b', and 'c'.
 * 
 * 
 * Given a string s, return the total appeal of all of its substrings.
 * 
 * A substring is a contiguous sequence of characters within a string.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: s = "abbca"
 * Output: 28
 * Explanation: The following are the substrings of "abbca":
 * - Substrings of length 1: "a", "b", "b", "c", "a" have an appeal of 1, 1, 1,
 * 1, and 1 respectively. The sum is 5.
 * - Substrings of length 2: "ab", "bb", "bc", "ca" have an appeal of 2, 1, 2,
 * and 2 respectively. The sum is 7.
 * - Substrings of length 3: "abb", "bbc", "bca" have an appeal of 2, 2, and 3
 * respectively. The sum is 7.
 * - Substrings of length 4: "abbc", "bbca" have an appeal of 3 and 3
 * respectively. The sum is 6.
 * - Substrings of length 5: "abbca" has an appeal of 3. The sum is 3.
 * The total sum is 5 + 7 + 7 + 6 + 3 = 28.
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: s = "code"
 * Output: 20
 * Explanation: The following are the substrings of "code":
 * - Substrings of length 1: "c", "o", "d", "e" have an appeal of 1, 1, 1, and
 * 1 respectively. The sum is 4.
 * - Substrings of length 2: "co", "od", "de" have an appeal of 2, 2, and 2
 * respectively. The sum is 6.
 * - Substrings of length 3: "cod", "ode" have an appeal of 3 and 3
 * respectively. The sum is 6.
 * - Substrings of length 4: "code" has an appeal of 4. The sum is 4.
 * The total sum is 4 + 6 + 6 + 4 = 20.
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= s.length <= 10^5
 * s consists of lowercase English letters.
 * 
 * 
 */

// @lc code=start
class Solution {
    fun appealSum0(s: String): Long {
        return (1..s.length).sumOf { windowSize ->
            var left = 0
            var right = 0
            val count = IntArray(26)
            var appeal = 0L
            fun Int.getKey() = s[this] - 'a'
            fun countIn() {
                val oldValue = count[right.getKey()]
                if (oldValue == 0) appeal += 1
                count[right.getKey()] = oldValue + 1
                right += 1
            }
            fun countOut() {
                val oldValue = count[left.getKey()]
                if (oldValue == 1) appeal -= 1
                count[left.getKey()] = oldValue - 1
                left += 1
            }
            repeat(windowSize) { countIn() }
            appeal + (windowSize..<s.length).sumOf { 
                countIn()
                countOut()
                appeal
            }
        }
    }

    fun appealSum(s: String): Long {
        val lastPos = IntArray(26) { -1 }
        var total = 0L
        var cur = 0L
        for (i in s.indices) {
            val key = s[i] - 'a'
            cur += i - lastPos[key]
            lastPos[key] = i
            total += cur
        }
        return total
    }
}
// @lc code=end

