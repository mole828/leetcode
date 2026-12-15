package p1992

import java.util.PriorityQueue
import java.util.Queue

/*
 * @lc app=leetcode id=1992 lang=kotlin
 *
 * [1992] Find All Groups of Farmland
 *
 * https://leetcode.com/problems/find-all-groups-of-farmland/description/
 *
 * algorithms
 * Medium (75.54%)
 * Likes:    1465
 * Dislikes: 93
 * Total Accepted:    151.8K
 * Total Submissions: 200.1K
 * Testcase Example:  '[[1,0,0],[0,1,1],[0,1,1]]'
 *
 * You are given a 0-indexed m x n binary matrix land where a 0 represents a
 * hectare of forested land and a 1 represents a hectare of farmland.
 * 
 * To keep the land organized, there are designated rectangular areas of
 * hectares that consist entirely of farmland. These rectangular areas are
 * called groups. No two groups are adjacent, meaning farmland in one group is
 * not four-directionally adjacent to another farmland in a different group.
 * 
 * land can be represented by a coordinate system where the top left corner of
 * land is (0, 0) and the bottom right corner of land is (m-1, n-1). Find the
 * coordinates of the top left and bottom right corner of each group of
 * farmland. A group of farmland with a top left corner at (r1, c1) and a
 * bottom right corner at (r2, c2) is represented by the 4-length array [r1,
 * c1, r2, c2].
 * 
 * Return a 2D array containing the 4-length arrays described above for each
 * group of farmland in land. If there are no groups of farmland, return an
 * empty array. You may return the answer in any order.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: land = [[1,0,0],[0,1,1],[0,1,1]]
 * Output: [[0,0,0,0],[1,1,2,2]]
 * Explanation:
 * The first group has a top left corner at land[0][0] and a bottom right
 * corner at land[0][0].
 * The second group has a top left corner at land[1][1] and a bottom right
 * corner at land[2][2].
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: land = [[1,1],[1,1]]
 * Output: [[0,0,1,1]]
 * Explanation:
 * The first group has a top left corner at land[0][0] and a bottom right
 * corner at land[1][1].
 * 
 * 
 * Example 3:
 * 
 * 
 * Input: land = [[0]]
 * Output: []
 * Explanation:
 * There are no groups of farmland.
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * m == land.length
 * n == land[i].length
 * 1 <= m, n <= 300
 * land consists of only 0's and 1's.
 * Groups of farmland are rectangular in shape.
 * 
 * 
 */

// @lc code=start
class Solution {
    fun findFarmland(land: Array<IntArray>): Array<IntArray> {
        val m = land.size
        val n = land.first().size
        val ans = mutableListOf<IntArray>()
        land.forEachIndexed { i, row -> row.forEachIndexed { j, x ->
            if (x==0 || j!=0 && row[j-1]!=0 || i!=0 && land[i-1][j]!=0) return@forEachIndexed 
            var r = i
            while (r + 1 < m && land[r+1][j] != 0) r += 1
            var c = j
            while (c + 1 < n && row[c + 1] != 0) c += 1
            ans.add(intArrayOf(i,j,r,c))
        } }
        return ans.toTypedArray()
    }
}
// @lc code=end

