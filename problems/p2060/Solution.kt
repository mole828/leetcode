package p2060

/*
 * @lc app=leetcode id=2060 lang=kotlin
 *
 * [2060] Check if an Original String Exists Given Two Encoded Strings
 *
 * https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/description/
 *
 * algorithms
 * Hard (43.51%)
 * Likes:    336
 * Dislikes: 166
 * Total Accepted:    23.5K
 * Total Submissions: 50.6K
 * Testcase Example:  '"internationalization"\n"i18n"'
 *
 * An original string, consisting of lowercase English letters, can be encoded
 * by the following steps:
 * 
 * 
 * Arbitrarily split it into a sequence of some number of non-empty
 * substrings.
 * Arbitrarily choose some elements (possibly none) of the sequence, and
 * replace each with its length (as a numeric string).
 * Concatenate the sequence as the encoded string.
 * 
 * 
 * For example, one way to encode an original string "abcdefghijklmnop" might
 * be:
 * 
 * 
 * Split it as a sequence: ["ab", "cdefghijklmn", "o", "p"].
 * Choose the second and third elements to be replaced by their lengths,
 * respectively. The sequence becomes ["ab", "12", "1", "p"].
 * Concatenate the elements of the sequence to get the encoded string:
 * "ab121p".
 * 
 * 
 * Given two encoded strings s1 and s2, consisting of lowercase English letters
 * and digits 1-9 (inclusive), return true if there exists an original string
 * that could be encoded as both s1 and s2. Otherwise, return false.
 * 
 * Note: The test cases are generated such that the number of consecutive
 * digits in s1 and s2 does not exceed 3.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: s1 = "internationalization", s2 = "i18n"
 * Output: true
 * Explanation: It is possible that "internationalization" was the original
 * string.
 * - "internationalization" 
 * ⁠ -> Split:       ["internationalization"]
 * ⁠ -> Do not replace any element
 * ⁠ -> Concatenate:  "internationalization", which is s1.
 * - "internationalization"
 * ⁠ -> Split:       ["i", "nternationalizatio", "n"]
 * ⁠ -> Replace:     ["i", "18",                 "n"]
 * ⁠ -> Concatenate:  "i18n", which is s2
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: s1 = "l123e", s2 = "44"
 * Output: true
 * Explanation: It is possible that "leetcode" was the original string.
 * - "leetcode" 
 * ⁠ -> Split:      ["l", "e", "et", "cod", "e"]
 * ⁠ -> Replace:    ["l", "1", "2",  "3",   "e"]
 * ⁠ -> Concatenate: "l123e", which is s1.
 * - "leetcode" 
 * ⁠ -> Split:      ["leet", "code"]
 * ⁠ -> Replace:    ["4",    "4"]
 * ⁠ -> Concatenate: "44", which is s2.
 * 
 * 
 * Example 3:
 * 
 * 
 * Input: s1 = "a5b", s2 = "c5b"
 * Output: false
 * Explanation: It is impossible.
 * - The original string encoded as s1 must start with the letter 'a'.
 * - The original string encoded as s2 must start with the letter 'c'.
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= s1.length, s2.length <= 40
 * s1 and s2 consist of digits 1-9 (inclusive), and lowercase English letters
 * only.
 * The number of consecutive digits in s1 and s2 does not exceed 3.
 * 
 * 
 */

// @lc code=start
class Solution {
    fun possiblyEquals(s1: String, s2: String): Boolean {
        val memo = mutableMapOf<Triple<Int,Int,Int>, Boolean>()
        fun dfs(index1: Int, index2: Int, diff: Int): Boolean = memo.getOrPut(
            Triple(index1, index2, diff)
        ) {
            if (index1 == s1.length && index2 == s2.length) return@getOrPut diff == 0
            if (index1 < s1.length && s1[index1].isDigit()) {
                var x = 0
                var k = index1
                while (k < s1.length && s1[k].isDigit()) {
                    x = x * 10 + (s1[k] - '0')
                    if (dfs(k+1, index2, diff+x)) return@getOrPut true
                    k += 1
                }
                return@getOrPut false
            }
            if (index2 < s2.length && s2[index2].isDigit()) {
                var x = 0
                var k = index2
                while (k < s2.length && s2[k].isDigit()) {
                    x = x * 10 + (s2[k] - '0')
                    if (dfs(index1, k + 1, diff-x)) return@getOrPut true
                    k += 1
                }
                return@getOrPut false
            }
            if (diff < 0) return@getOrPut index1 < s1.length && dfs(index1+1, index2, diff+1)
            if (diff > 0) return@getOrPut index2 < s2.length && dfs(index1, index2+1, diff-1)

            return@getOrPut index1 < s1.length && index2 < s2.length && s1[index1] == s2[index2] && dfs(index1+1, index2+1, 0)
        }

        return dfs(0,0,0)
    }
}
// @lc code=end

