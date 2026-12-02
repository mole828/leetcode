package p1202

/*
 * @lc app=leetcode id=1202 lang=kotlin
 *
 * [1202] Smallest String With Swaps
 *
 * https://leetcode.com/problems/smallest-string-with-swaps/description/
 *
 * algorithms
 * Medium (60.81%)
 * Likes:    3987
 * Dislikes: 169
 * Total Accepted:    162.2K
 * Total Submissions: 262.9K
 * Testcase Example:  '"dcab"\n[[0,3],[1,2]]'
 *
 * You are given a string s, and an array of pairs of indices in the string
 * pairs where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.
 * 
 * You can swap the characters at any pair of indices in the given pairs any
 * number of times.
 * 
 * Return the lexicographically smallest string that s can be changed to after
 * using the swaps.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: s = "dcab", pairs = [[0,3],[1,2]]
 * Output: "bacd"
 * Explaination: 
 * Swap s[0] and s[3], s = "bcad"
 * Swap s[1] and s[2], s = "bacd"
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
 * Output: "abcd"
 * Explaination: 
 * Swap s[0] and s[3], s = "bcad"
 * Swap s[0] and s[2], s = "acbd"
 * Swap s[1] and s[2], s = "abcd"
 * 
 * Example 3:
 * 
 * 
 * Input: s = "cba", pairs = [[0,1],[1,2]]
 * Output: "abc"
 * Explaination: 
 * Swap s[0] and s[1], s = "bca"
 * Swap s[1] and s[2], s = "bac"
 * Swap s[0] and s[1], s = "abc"
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= s.length <= 10^5
 * 0 <= pairs.length <= 10^5
 * 0 <= pairs[i][0], pairs[i][1] < s.length
 * s only contains lower case English letters.
 * 
 * 
 */

// @lc code=start
class Solution {
    @Deprecated("timelimit")
    fun smallestStringWithSwaps0(s: String, pairs: List<List<Int>>): String {
        val groups = Array<MutableSet<Int>>(s.length) { mutableSetOf<Int>() }
        groups.apply {
            forEachIndexed { i, v -> v.add(i) }
        }
        pairs.forEach { pair ->
            val (a, b) = pair
            val groupA = groups[a]
            val groupB = groups[b]
            if (groupA == groupB) return@forEach
            groupA.addAll(groupB)
            groupB.forEach {
                groups[it] = groupA
            }
        }
        val ans = CharArray(s.length)
        groups.distinct().forEach { group ->
            println(group)
            val sortedIndex = group.sorted()
            val sortedChar = group.map { s[it] }.sorted()
            sortedIndex.zip(sortedChar).forEach { pair ->
                val (i, v) = pair
                ans[i] = v
            }
        }
        return ans.concatToString()
    }


    fun smallestStringWithSwaps(s: String, pairs: List<List<Int>>): String {
        val n = s.length
        val parent = IntArray(n) { it }
        fun find(x: Int): Int {
            if (parent[x] != x) parent[x] = find(parent[x])
            return parent[x]
        }
        pairs.forEach { (x, y) -> parent[find(x)] = find(y) }

        val indexGroups = mutableMapOf<Int, MutableList<Int>>()
        for (i in 0 until n) indexGroups.getOrPut(find(i)) { mutableListOf() }.add(i)

        val ans = CharArray(n)
        (0 until n).groupBy { find(it) }.values.forEach { group ->
            val chars = group.map { s[it] }.sorted()
            group.forEachIndexed { k, i -> ans[i] = chars[k] }
        }
        return ans.concatToString()
    }
}
// @lc code=end

